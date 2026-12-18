package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/")
public class UserController {
    
    @GetMapping    
    public String greeting(){

        return """
        <!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Server Status | Spring Boot</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            min-height: 100vh;
            background: #09090b;
            color: #e4e4e7;
            font-family: Inter, system-ui, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        .container {
            width: 100%;
            max-width: 850px;
        }

        .header {
            display: flex;
            align-items: center;
            gap: 12px;
            margin-bottom: 35px;
        }

        .logo {
            width: 42px;
            height: 42px;
            background: #16a34a;
            border-radius: 12px;
            display: grid;
            place-items: center;
            font-size: 22px;
            color: white;
        }

        .header h2 {
            font-size: 18px;
            font-weight: 600;
        }

        .header p {
            font-size: 12px;
            color: #71717a;
            margin-top: 3px;
        }

        .card {
            background: #111113;
            border: 1px solid #27272a;
            border-radius: 18px;
            padding: 35px;
        }

        .status {
            display: inline-flex;
            align-items: center;
            gap: 9px;
            padding: 8px 13px;
            background: #052e16;
            color: #4ade80;
            border: 1px solid #166534;
            border-radius: 30px;
            font-size: 12px;
            font-weight: 600;
            letter-spacing: 1px;
        }

        .dot {
            height: 8px;
            width: 8px;
            border-radius: 50%;
            background: #4ade80;
            box-shadow: 0 0 10px #4ade80;
            animation: pulse 1.5s infinite;
        }

        @keyframes pulse {
            50% { opacity: 0.3; }
        }

        h1 {
            font-size: clamp(30px, 5vw, 46px);
            margin-top: 25px;
            letter-spacing: -1.5px;
        }

        .description {
            color: #a1a1aa;
            margin-top: 12px;
            line-height: 1.7;
            font-size: 14px;
        }

        .divider {
            height: 1px;
            background: #27272a;
            margin: 30px 0;
        }

        .grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 15px;
        }

        .item {
            padding: 20px;
            border: 1px solid #27272a;
            border-radius: 12px;
            background: #18181b;
        }

        .label {
            color: #71717a;
            font-size: 12px;
            margin-bottom: 12px;
        }

        .value {
            font-size: 18px;
            font-weight: 600;
        }

        .green {
            color: #4ade80;
        }

        .terminal {
            margin-top: 25px;
            padding: 20px;
            background: #09090b;
            border: 1px solid #27272a;
            border-radius: 12px;
            font-family: monospace;
            font-size: 13px;
            line-height: 2;
            color: #a1a1aa;
        }

        .terminal .success {
            color: #4ade80;
        }

        .terminal .command {
            color: #60a5fa;
        }

        .footer {
            text-align: center;
            color: #52525b;
            font-size: 12px;
            margin-top: 25px;
        }

        @media(max-width: 550px) {
            .card {
                padding: 23px;
            }

            .grid {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>

<body>

<div class="container">

    <header class="header">
        <div class="logo">☕</div>
        <div>
            <h2>Spring Boot Server</h2>
            <p>Application Runtime Dashboard</p>
        </div>
    </header>

    <main class="card">

        <div class="status">
            <span class="dot"></span>
            SERVER ONLINE
        </div>

        <h1>Your server is running.</h1>

        <p class="description">
            Congratulations! Your Spring Boot application has started
            successfully and is ready to accept incoming requests.
        </p>

        <div class="divider"></div>

        <div class="grid">

            <div class="item">
                <div class="label">SERVER STATUS</div>
                <div class="value green">● Operational</div>
            </div>

            <div class="item">
                <div class="label">FRAMEWORK</div>
                <div class="value">Spring Boot</div>
            </div>

            <div class="item">
                <div class="label">SERVER PORT</div>
                <div class="value">8080</div>
            </div>

            <div class="item">
                <div class="label">CURRENT TIME</div>
                <div class="value" id="clock">--:--:--</div>
            </div>

        </div>

        <div class="terminal">
            <div><span class="command">$</span> spring-boot application status</div>
            <div class="success">✓ Application started successfully</div>
            <div class="success">✓ Embedded Tomcat initialized</div>
            <div class="success">✓ HTTP server listening on port 8080</div>
            <div class="success">✓ Ready to handle requests</div>
        </div>

    </main>

    <footer class="footer">
        Powered by Spring Boot · Java Backend Application
    </footer>

</div>

<script>
    function updateClock() {
        document.getElementById("clock").textContent =
            new Date().toLocaleTimeString();
    }

    updateClock();
    setInterval(updateClock, 1000);
</script>

</body>
</html>""";
    }
}
