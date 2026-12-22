<#import "macros.ftl" as macros />

<@macros.header />
<form action="" method="get">
    <table class="table">
        <tr>
            <td>Transaction Id:</td>
            <td><input name="transactionId" class="form-control"/></td>
            <td><input type="submit" value="Find Transaction Refundable Amount" class="btn btn-secondary"></td>
        </tr>
    </table>
</form>


<#if transactionRefundableDetails??>
    <p class="h6">Initiate refund:</p>
    <table class="table">
        <tr>
            <td>Refundable Amount</td>
            <td>${transactionRefundableDetails.refundableMoney.amount?string["0.00"]}</td>
        </tr>
    </table>
    <form action="submitRefund" method="post">
        <input type="hidden" name="transactionId" value="${transactionRefundableDetails.transactionId}"/>
        <table class="table">
            <tr>
                <td>Amount to refund:</td>
                <td><input name="amount" class="form-control"/></td>
            </tr>
            <tr>
                <td>Vat Category:</td>
                <td><#include 'vat-category.ftl' /></td>
            </tr>
            <tr>
                <td>Description:</td>
                <td><input name="description" class="form-control"/></td>
            </tr>
            <tr>
                <td>Refund reason:</td>
                <td>
                    <select name="refundReason" class="form-control">
                        <option value="">None</option>
                        <#list refundReasons as reason>
                            <option value="${reason}">${reason}</option>
                        </#list>
                    </select>
                </td>
            </tr>
            <tr>
                <td>Consumer first name:</td>
                <td><input name="consumerFirstName" class="form-control"/></td>
            </tr>
            <tr>
                <td>Consumer last name:</td>
                <td><input name="consumerLastName" class="form-control"/></td>
            </tr>
            <tr>
                <td>Consumer email:</td>
                <td><input type="email" name="consumerEmail" class="form-control"/></td>
            </tr>
            <tr>
                <td colspan="2" class="text-center"><input type="submit" value="Submit a Refund"
                                                           class="btn btn-primary"/></td>
            </tr>
        </table>

    </form>
</#if>
<@macros.footer />