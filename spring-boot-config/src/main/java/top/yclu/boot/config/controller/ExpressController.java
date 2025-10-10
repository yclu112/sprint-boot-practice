package top.yclu.boot.config.controller;


import org.springframework.web.bind.annotation.*;
import top.yclu.boot.config.enums.ExpressStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/express")
public class ExpressController {

    @GetMapping("/{status}")
    public String checkExpressStatus(@PathVariable ExpressStatus status) {
        return "快递状态: " + status.getLabel();
    }

    @GetMapping("/express/statuses")
    public List<Map<String, String>> getAllStatuses() {
        List<Map<String, String>> list = new ArrayList<>();
        for (ExpressStatus status : ExpressStatus.values()) {
            Map<String, String> item = new HashMap<>();
            item.put("value", status.name());
            item.put("label", status.getLabel());
            list.add(item);
        }
        return list;
    }

    @PostMapping("/express/update")
    public String updateExpress(@RequestParam String orderNo, @RequestParam ExpressStatus status) {
        return "快递单号 " + orderNo + " 状态已更新为: " + status.getLabel();
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.yclu.boot.config.enums.ExpressStatus;

@RestController
@RequestMapping("/express")
public class ExpressController {
    @GetMapping("/{status}")
    public String checkExpressStatus(@PathVariable ExpressStatus status) {
        return status.getLabel();
    }
}
