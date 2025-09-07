package com.alirezasn80.Todo.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/admin")
class AdminController {

    @GetMapping("/hi")
    fun sayHi() = "Hi Admin!"
}