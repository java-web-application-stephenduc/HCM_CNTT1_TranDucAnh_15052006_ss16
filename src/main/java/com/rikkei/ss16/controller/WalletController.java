package com.rikkei.ss16.controller;

import com.rikkei.ss16.repository.WalletRepository;
import com.rikkei.ss16.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/wallet")
public class WalletController {
    @Autowired
    private WalletService walletService;

}
