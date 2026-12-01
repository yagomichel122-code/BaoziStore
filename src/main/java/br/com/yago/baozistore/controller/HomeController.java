
package br.com.yago.baozistore.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String inicio() {
        return """
            <!DOCTYPE html>
            <html lang="pt-BR">
            <head>
                <meta charset="UTF-8">
                <title>Baozistore</title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        background: #f2f2f2;
                        text-align: center;
                        padding: 80px;
                    }
                    h1 { color: #2457a7; }
                    .painel {
                        background: white;
                        padding: 40px;
                        border-radius: 12px;
                        max-width: 600px;
                        margin: auto;
                    }
                </style>
            </head>
            <body>
                <div class="painel">
                    <h1>BAOZISTORE</h1>
                    <h2>Sistema de Gerenciamento</h2>
                    <p>Bem-vindo ao sistema Baozistore!</p>
                    <p>Controle de clientes, produtos e pedidos.</p>
                </div>
            </body>
            </html>
            """;
    }
}

