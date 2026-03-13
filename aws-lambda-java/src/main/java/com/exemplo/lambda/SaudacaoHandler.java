package com.exemplo.lambda;

// Imports — cada um traz funcionalidade especifica
import com.amazonaws.services.lambda.runtime.Context;           // informacao sobre a execucao
import com.amazonaws.services.lambda.runtime.RequestHandler;    // interface que a Lambda exige
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;   // pedido HTTP
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;  // resposta HTTP

import java.time.LocalDateTime;        // data e hora atual
import java.time.format.DateTimeFormatter; // formatar data/hora
import java.util.Map;                  // para headers HTTP

/**
 * SaudacaoHandler — Handler principal da AWS Lambda.
 *
 * Implementa RequestHandler com dois tipos genericos:
 *   - INPUT:  APIGatewayProxyRequestEvent  (o pedido HTTP que chega do browser)
 *   - OUTPUT: APIGatewayProxyResponseEvent  (a resposta HTTP que volta ao browser)
 *
 * Quando alguem acede ao URL no browser, a AWS chama o metodo handleRequest().
 */
public class SaudacaoHandler
        implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {

    // Constante — formatador de data/hora portugues
    private static final DateTimeFormatter FORMATO_PT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    /**
     * Metodo principal — chamado automaticamente pela AWS Lambda.
     *
     * @param request  o pedido HTTP (contem query strings, headers, body, etc.)
     * @param context  informacao sobre a execucao (tempo restante, nome da funcao, etc.)
     * @return         a resposta HTTP (status code, headers, body)
     */
    @Override
    public APIGatewayProxyResponseEvent handleRequest(
            APIGatewayProxyRequestEvent request,
            Context context) {

        // 1. Obter o parametro "nome" da query string (?nome=Ana)
        String nome = obterNome(request);

        // 2. Determinar a saudacao com base na hora atual
        String saudacao = obterSaudacao();

        // 3. Obter a data/hora formatada
        String dataHora = LocalDateTime.now().format(FORMATO_PT);

        // 4. Construir a pagina HTML de resposta
        String html = construirHTML(saudacao, nome, dataHora);

        // 5. Criar e devolver a resposta HTTP
        APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent();
        response.setStatusCode(200);                                    // HTTP 200 OK
        response.setHeaders(Map.of("Content-Type", "text/html"));       // dizer ao browser que e HTML
        response.setBody(html);                                         // o conteudo da pagina

        return response;
    }

    /**
     * Extrai o parametro "nome" da query string.
     * Se nao existir, retorna "Mundo" como valor padrao.
     */
    private String obterNome(APIGatewayProxyRequestEvent request) {
        // getQueryStringParameters() pode ser null se nao houver parametros
        Map<String, String> params = request.getQueryStringParameters();

        if (params != null && params.containsKey("nome")) {
            return params.get("nome");
        }

        return "Mundo"; // valor padrao
    }

    /**
     * Retorna uma saudacao com base na hora atual.
     * Demonstra: if/else if/else, LocalDateTime, comparacoes.
     */
    private String obterSaudacao() {
        int hora = LocalDateTime.now().getHour(); // 0 a 23

        if (hora < 12) {
            return "Bom dia";
        } else if (hora < 20) {
            return "Boa tarde";
        } else {
            return "Boa noite";
        }
    }

    /**
     * Constroi uma pagina HTML simples.
     * Demonstra: text blocks (Java 15+), String.formatted(), concatenacao.
     */
    private String construirHTML(String saudacao, String nome, String dataHora) {
        // Text block (""") — string multi-linha (Java 15+)
        // %s e substituido pelos argumentos de .formatted()
        return """
                <!DOCTYPE html>
                <html lang="pt">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Lambda Java</title>
                    <style>
                        * { margin: 0; padding: 0; box-sizing: border-box; }
                        body {
                            min-height: 100vh;
                            display: flex;
                            align-items: center;
                            justify-content: center;
                            font-family: system-ui, sans-serif;
                            background: linear-gradient(135deg, #1a1a2e 0%%, #16213e 50%%, #0f3460 100%%);
                            color: #e0e0e0;
                        }
                        .card {
                            background: rgba(255,255,255,0.05);
                            border: 1px solid rgba(255,255,255,0.1);
                            border-radius: 16px;
                            padding: 48px;
                            text-align: center;
                            backdrop-filter: blur(10px);
                            max-width: 500px;
                        }
                        .saudacao {
                            font-size: 2.5rem;
                            font-weight: 700;
                            background: linear-gradient(90deg, #f89820, #e74c3c);
                            -webkit-background-clip: text;
                            -webkit-text-fill-color: transparent;
                            margin-bottom: 8px;
                        }
                        .nome { font-size: 1.2rem; color: #a0a0a0; margin-bottom: 24px; }
                        .data { font-size: 0.9rem; color: #5382a1; }
                        .badge {
                            display: inline-block;
                            background: rgba(248,152,32,0.15);
                            color: #f89820;
                            padding: 4px 12px;
                            border-radius: 20px;
                            font-size: 0.75rem;
                            margin-top: 20px;
                        }
                        .dica {
                            margin-top: 24px;
                            font-size: 0.8rem;
                            color: #666;
                        }
                        code {
                            background: rgba(255,255,255,0.08);
                            padding: 2px 8px;
                            border-radius: 4px;
                            font-size: 0.8rem;
                        }
                    </style>
                </head>
                <body>
                    <div class="card">
                        <div class="saudacao">%s!</div>
                        <div class="nome">%s</div>
                        <div class="data">%s</div>
                        <div class="badge">Java 21 + AWS Lambda</div>
                        <div class="dica">
                            Experimenta: <code>?nome=Ana</code> no URL
                        </div>
                    </div>
                </body>
                </html>
                """.formatted(saudacao, nome, dataHora);
    }
}
