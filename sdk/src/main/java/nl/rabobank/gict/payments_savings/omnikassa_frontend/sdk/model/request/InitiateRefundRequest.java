package nl.rabobank.gict.payments_savings.omnikassa_frontend.sdk.model.request;


import kong.unirest.json.JSONObject;

import nl.rabobank.gict.payments_savings.omnikassa_frontend.sdk.model.JsonConvertible;
import nl.rabobank.gict.payments_savings.omnikassa_frontend.sdk.model.Money;
import nl.rabobank.gict.payments_savings.omnikassa_frontend.sdk.model.enums.RefundReason;
import nl.rabobank.gict.payments_savings.omnikassa_frontend.sdk.model.enums.VatCategory;

/**
 * class for initiating refund
 */
public class InitiateRefundRequest implements JsonConvertible {

    private final Money money;
    private final String description;
    private final VatCategory vatCategory;
    private final RefundReason refundReason;


    public InitiateRefundRequest(Money money, String description, VatCategory vatCategory) {
        this(money, description, vatCategory, null);
    }

    public InitiateRefundRequest(Money money, String description, VatCategory vatCategory, RefundReason refundReason) {
        this.money = money;
        this.description = description;
        this.vatCategory = vatCategory;
        this.refundReason = refundReason;
    }

    @Override
    public JSONObject asJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("money", money.asJson());
        jsonObject.put("description", description);
        jsonObject.put("vatCategory", vatCategory);
        if (refundReason != null) {
            jsonObject.put("refundReason", refundReason.toString());
        }
        return jsonObject;
    }
}
