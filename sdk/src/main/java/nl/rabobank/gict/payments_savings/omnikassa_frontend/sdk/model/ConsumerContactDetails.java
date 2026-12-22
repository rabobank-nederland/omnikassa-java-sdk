package nl.rabobank.gict.payments_savings.omnikassa_frontend.sdk.model;

import kong.unirest.json.JSONObject;

/**
 * Optional consumer contact details for a refund request.
 */
public final class ConsumerContactDetails implements JsonConvertible {
    private final String firstName;
    private final String lastName;
    private final String email;

    /**
     * @param firstName optional consumer first name
     * @param lastName optional consumer last name
     * @param email optional consumer email address
     */
    public ConsumerContactDetails(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public JSONObject asJson() {
        JSONObject jsonObject = new JSONObject();
        if (firstName != null) {
            jsonObject.put("firstName", firstName);
        }
        if (lastName != null) {
            jsonObject.put("lastName", lastName);
        }
        if (email != null) {
            jsonObject.put("email", email);
        }
        return jsonObject;
    }
}
