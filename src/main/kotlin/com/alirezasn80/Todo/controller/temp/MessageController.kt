package com.alirezasn80.Todo.controller.temp

import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
class MessageController {

    @RequestMapping("/hello")
    fun sayHello() = "Hello World"
}