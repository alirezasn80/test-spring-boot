package com.alirezasn80.Todo.controller.temp

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.RequestMapping


@Controller
class HomeController {

    @RequestMapping("/")
    fun index() = "index.html"

}