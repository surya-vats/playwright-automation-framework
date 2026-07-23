package com.api;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;

public class ComplaintApiHelper {
	private static final String ENDPOINT = "https://wboms.appsavy.com/api/AppsavyRestService/PushdataJSONClient";

    public static APIResponse registerComplaint(APIRequestContext request, String feederId, String consumerId) {
        String payload = String.format("""
            {
                "SID": "444",
                "CCC_ID": "3154206",
                "COMPLAINT_SUB_TYPE_CODE": "WB_ORSN",
                "COMPLAINT_TYPE_CODE": "101",
                "CONNECTION_STATUS": "ok",
                "CONSUMER_ID": "%s",
                "CONSUMER_NAME": "Surya Prakash",
                "CRM_ID": "CRM101",
                "DT_ID": "9901U",
                "FEEDER_ID": "%s",
                "LANDMARK": "near post office",
                "MOBILE_NUMBER": "9155208902",
                "POLE_ID": "",
                "REMARKS": "Testing by surya",
                "TIME_STAMP": ""
            }
            """, consumerId, feederId);

        return request.post(ENDPOINT, RequestOptions.create()
                .setHeader("sid", "444")
                .setHeader("pid", "342")
                .setHeader("fid", "12558")
                .setHeader("cid", "1")
                .setHeader("uid", "outage_api")
                .setHeader("roleid", "1810")
                .setHeader("TokenKey", "2021591e-a032-4ca9-999d-5e4008ca188b")
                .setHeader("Content-Type", "application/json")
                .setData(payload));
    }

    public static String extractComplaintId(APIResponse response) {
        JsonObject outer = JsonParser.parseString(response.text()).getAsJsonObject();
        String resultMessage = outer.get("resultmessage").getAsString();
        JsonObject inner = JsonParser.parseString(resultMessage).getAsJsonObject();
        return inner.get("Unique_ID_OMS").getAsString();
    }

}
