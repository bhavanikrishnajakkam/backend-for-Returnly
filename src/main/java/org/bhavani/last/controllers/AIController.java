package org.bhavani.last.controllers;

import org.bhavani.last.service.CompanyMetrics;
import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.chat.client.ResponseEntity;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
//import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin("*")
@RestController
@RequestMapping("api")
public class AIController {

    @GetMapping("abc")
    Map<String,String> abc(){
        System.out.println("abc called");
        return Map.of("message","Hello World");
    }

    private ChatClient chatClient;
    private CompanyMetrics companyMetrics;

    public AIController(ChatClient.Builder builder, ChatMemory chatMemory, CompanyMetrics companyMetrics) {
//        ChatMemory
    this.companyMetrics = companyMetrics;
        chatClient= builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();

        map.put("apple", "AAPL");
        map.put("microsoft", "MSFT");
        map.put("amazon", "AMZN");
        map.put("alphabet class a", "GOOGL");
        map.put("alphabet class c", "GOOG");
        map.put("meta platforms", "META");
        map.put("tesla", "TSLA");
        map.put("nvidia", "NVDA");
        map.put("berkshire hathaway class b", "BRK.B");
        map.put("jpmorgan chase", "JPM");
        map.put("johnson & johnson", "JNJ");
        map.put("visa", "V");
        map.put("procter & gamble", "PG");
        map.put("unitedhealth group", "UNH");
        map.put("home depot", "HD");
        map.put("mastercard", "MA");
        map.put("exxon mobil", "XOM");
        map.put("pfizer", "PFE");
        map.put("chevron", "CVX");
        map.put("coca-cola", "KO");
        map.put("pepsico", "PEP");
        map.put("walmart", "WMT");
        map.put("abbvie", "ABBV");
        map.put("bank of america", "BAC");
        map.put("adobe", "ADBE");
        map.put("cisco systems", "CSCO");
        map.put("intel", "INTC");
        map.put("comcast", "CMCSA");
        map.put("netflix", "NFLX");
        map.put("oracle", "ORCL");
        map.put("nike", "NKE");
        map.put("mcdonald’s", "MCD");
        map.put("thermo fisher scientific", "TMO");
        map.put("salesforce", "CRM");
        map.put("broadcom", "AVGO");
        map.put("accenture", "ACN");
        map.put("abbott laboratories", "ABT");
        map.put("costco wholesale", "COST");
        map.put("verizon communications", "VZ");
        map.put("merck & co.", "MRK");
        map.put("walt disney", "DIS");
        map.put("qualcomm", "QCOM");
        map.put("texas instruments", "TXN");
        map.put("honeywell international", "HON");
        map.put("amgen", "AMGN");
        map.put("raytheon technologies", "RTX");
        map.put("boeing", "BA");
        map.put("goldman sachs", "GS");
        map.put("morgan stanley", "MS");
        map.put("caterpillar", "CAT");
        map.put("3m", "MMM");
        map.put("intuit", "INTU");
        map.put("starbucks", "SBUX");
        map.put("paypal holdings", "PYPL");
        map.put("amd", "AMD");
        map.put("booking holdings", "BKNG");
        map.put("lockheed martin", "LMT");
        map.put("blackrock", "BLK");
        map.put("american express", "AXP");
        map.put("johnson controls", "JCI");
        map.put("charles schwab", "SCHW");
        map.put("general electric", "GE");
        map.put("general motors", "GM");
        map.put("ford motor", "F");
        map.put("delta air lines", "DAL");
        map.put("southwest airlines", "LUV");
        map.put("united airlines", "UAL");
        map.put("target", "TGT");
        map.put("colgate-palmolive", "CL");
        map.put("estee lauder", "EL");
        map.put("mondelez international", "MDLZ");
        map.put("kraft heinz", "KHC");
        map.put("cigna", "CI");
        map.put("humana", "HUM");
        map.put("cvs health", "CVS");
        map.put("medtronic", "MDT");
        map.put("eli lilly and co.", "LLY");
        map.put("gilead sciences", "GILD");
        map.put("intuitive surgical", "ISRG");
        map.put("servicenow", "NOW");
        map.put("snowflake", "SNOW");
        map.put("palantir technologies", "PLTR");
        map.put("uber technologies", "UBER");
        map.put("lyft", "LYFT");
        map.put("airbnb", "ABNB");
        map.put("spotify", "SPOT");
        map.put("zoom video", "ZM");
        map.put("doordash", "DASH");
        map.put("shopify", "SHOP");
        map.put("rivian automotive", "RIVN");
        map.put("lucid group", "LCID");
        map.put("byd company", "BYDDF");
        map.put("tencent holdings", "TCEHY");
        map.put("alibaba group", "BABA");
        map.put("baidu", "BIDU");
        map.put("sony group", "SONY");
        map.put("toyota motor", "TM");
        map.put("samsung electronics", "SSNLF");
        map.put("asml holding", "ASML");
        map.put("tsmc", "TSM");
        map.put("shell", "SHEL");
        map.put("bp", "BP");
        map.put("nestle", "NSRGY");
        map.put("unilever", "UL");
        map.put("roche holdings", "RHHBY");
        map.put("novartis", "NVS");

    }

    Map<String,String> map = new HashMap<>();


    @GetMapping("estimate")
    public Map<String,Object> Estimatedreturns(@RequestParam String company,@RequestParam String period,@RequestParam String amount){

        System.out.println("method called");

        String tempt= """
                You are a Financial Advisor AI.
                I will give you the company trends of {company}
                
                here is the data:
                {companymetrics}
                
                Use the following rules:
                1. Use CAGR (Compound Annual Growth Rate) or average price growth for realistic return projection.
                2. Calculate total value after {period} years for an investment of {amount} rupees.
                3. Subtract initial amount to get profit.
                4. Respond with **only** the numeric profit (no text or currency symbol).
                
                Example calculation:
                If CAGR = 10%% and amount = 100000, period = 5 years:
                Future Value = 100000 * (1 + 0.10)^5 = 161051 → profit = 61051
                
                Use realistic assumptions based on recent growth rate and profitability.
                analyze the data and based on that, give me the following answer:
                
                if i invest {amount} rupees int this company for {period} years , What will be the estimated profits in rupees?
                
                response should be just one line answer
                
                it should just be a number - the estimated profits
                no need of currency symbol also
                
                """;

        String companydata=companyMetrics.getcompanyMetrics(map.get(company.toLowerCase()));
        PromptTemplate promptTemplate=new PromptTemplate(tempt);
          Prompt prompt=  promptTemplate.create(Map.of("company",company,"period",period,"amount",amount,"companymetrics",companydata));

         String response= chatClient.prompt(prompt).call().content();
        Map<String,Object> map1=new HashMap<>();
        map1.put("Estimated profit ",response);
        return map1;
    }

}
