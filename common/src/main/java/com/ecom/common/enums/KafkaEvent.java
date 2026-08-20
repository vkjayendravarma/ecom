package com.ecom.common.enums;

public enum KafkaEvent {
    NEW_ORDER,
    ORDER_SUCCESS,

    ERP_FREEZE,
    ERP_FREEZE_READY, // response after freeze confirm
    ERP_FREEZE_CANNOT_FULFILL, // no stock

    ERP_ITEM_PAID, // covert freeze to confirm and confirm order
    ERP_ITEM_CONFIRM, // response that freeze to confirm
    ERP_PAYMENT_FAILED, // cancel order or unfreeze
    ERP_CANCEL_ORDER,

    PAYMENT_REQUEST,
    PAYMENT_RESPONSE
}
