package com.newyearflame.service;

import com.newyearflame.entity.Blessing;
import com.newyearflame.repository.BlessingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class BlessingService {
    private final BlessingRepository repository;

    private static final List<String> TEMPLATES = Arrays.asList(
            "{name} 为 {target} 送上最真挚的新年祝福：身体健康，万事如意，事业有成！",
            "{name} 祝 {target} 春节快乐，阖家幸福，步步高升！",
            "{name} 给 {target} 拜年啦：财运滚滚，心想事成！",
            "{name} 祝 {target} 新年红红火火，生活甜甜蜜蜜！",
            "{name} 为 {target} 送上新春祝福：平安喜乐，福星高照！",
            "{name} 祝 {target} 新年好运连连，所愿皆成！",
            "{name} 祝 {target} 岁岁安康，年年有余！",
            "{name} 送给 {target} 一份新年好运：顺心如意，喜事常伴！",
            "{name} 祝 {target} 事业蒸蒸日上，家庭幸福美满！",
            "{name} 恭祝 {target} 新年快乐，福气满满，吉祥如意！"
    );

    public BlessingService(BlessingRepository repository) {
        this.repository = repository;
    }

    public Blessing createBlessing(String name, String target, String customContent) {
        String safeName = normalize(name, "你");
        String safeTarget = normalize(target, "朋友");
        String content;
        if (customContent != null && !customContent.trim().isEmpty()) {
            String trimmed = customContent.trim();
            content = safeName + " 祝 " + safeTarget + "：" + trimmed;
        } else {
            String template = TEMPLATES.get(ThreadLocalRandom.current().nextInt(TEMPLATES.size()));
            content = template.replace("{name}", safeName).replace("{target}", safeTarget);
        }

        String id = UUID.randomUUID().toString().replace("-", "");
        Blessing blessing = new Blessing(id, safeName, safeTarget, content, LocalDateTime.now());
        return repository.save(blessing);
    }

    public Optional<Blessing> findById(String id) {
        return repository.findById(id);
    }

    private String normalize(String value, String fallback) {
        if (value == null) {
            return fallback;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? fallback : trimmed;
    }
}
