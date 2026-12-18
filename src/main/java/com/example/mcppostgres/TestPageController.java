package com.example.mcppostgres;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tools.jackson.databind.ObjectMapper;

@Controller
public class TestPageController {
    private final TestRepository repository;
    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public TestPageController(TestRepository repository, ChatClient.Builder chatClientBuilder, ObjectMapper objectMapper) {
        this.repository = repository;
        this.chatClient = chatClientBuilder.build();
        this.objectMapper = objectMapper;
    }

    @GetMapping("/")
    public String page(Model model) {
        model.addAttribute("rows", repository.findAll());
        return "index";
    }

    @PostMapping("/insert")
    public String insert(@RequestParam String name) {
        if (name != null && !name.isBlank()) repository.insert(name);
        return "redirect:/";
    }

    @PostMapping("/natural")
    public String natural(@RequestParam String command, RedirectAttributes redirectAttributes) {
        String result;
        try {
            String json = chatClient.prompt()
                    .system("将用户命令转换成 JSON，只允许 action 为 list、insert、delete、update。格式：{\"action\":\"list|insert|delete|update\",\"name\":\"可选名称\",\"id\":null}。不要输出 Markdown。delete 和 update 必须提供 id；update 的 name 是新名称；无法判断时使用 list。")
                    .user(command).call().content();
            Operation operation = objectMapper.readValue(json.replace("```json", "").replace("```", "").trim(), Operation.class);
            result = switch (operation.action()) {
                case "insert" -> operation.name() == null || operation.name().isBlank()
                        ? "插入失败：没有提供 name"
                        : "插入结果：" + repository.insert(operation.name()) + " row(s) inserted";
                case "delete" -> operation.id() == null
                        ? "删除失败：没有提供 id"
                        : "删除结果：" + repository.deleteById(operation.id()) + " row(s) deleted";
                case "update" -> operation.id() == null || operation.name() == null || operation.name().isBlank()
                        ? "修改失败：需要提供 id 和新的 name"
                        : "修改结果：" + repository.updateName(operation.id(), operation.name()) + " row(s) updated";
                default -> "查询结果：当前共有 " + repository.findAll().size() + " row(s)";
            };
        } catch (Exception e) {
            result = "处理失败：" + e.getMessage();
        }
        redirectAttributes.addFlashAttribute("result", result);
        return "redirect:/";
    }

    public record Operation(String action, String name, Long id) {}
}
