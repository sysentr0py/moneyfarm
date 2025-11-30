package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PaymentOrderStatus.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/PaymentOrderStatus;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Draft", "Authorised", "Confirmed", "Accepted", "Completed", "Cancelled", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaymentOrderStatus implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentOrderStatus[] $VALUES;
    private final String key;

    @SerializedName("draft")
    @SerialName("draft")
    public static final PaymentOrderStatus Draft = new PaymentOrderStatus("Draft", 0, "draft");

    @SerializedName("authorised")
    @SerialName("authorised")
    public static final PaymentOrderStatus Authorised = new PaymentOrderStatus("Authorised", 1, "authorised");

    @SerializedName("confirmed")
    @SerialName("confirmed")
    public static final PaymentOrderStatus Confirmed = new PaymentOrderStatus("Confirmed", 2, "confirmed");

    @SerializedName("accepted")
    @SerialName("accepted")
    public static final PaymentOrderStatus Accepted = new PaymentOrderStatus("Accepted", 3, "accepted");

    @SerializedName("completed")
    @SerialName("completed")
    public static final PaymentOrderStatus Completed = new PaymentOrderStatus("Completed", 4, "completed");

    @SerializedName("cancelled")
    @SerialName("cancelled")
    public static final PaymentOrderStatus Cancelled = new PaymentOrderStatus("Cancelled", 5, "cancelled");

    private static final /* synthetic */ PaymentOrderStatus[] $values() {
        return new PaymentOrderStatus[]{Draft, Authorised, Confirmed, Accepted, Completed, Cancelled};
    }

    public static EnumEntries<PaymentOrderStatus> getEntries() {
        return $ENTRIES;
    }

    public static PaymentOrderStatus valueOf(String str) {
        return (PaymentOrderStatus) Enum.valueOf(PaymentOrderStatus.class, str);
    }

    public static PaymentOrderStatus[] values() {
        return (PaymentOrderStatus[]) $VALUES.clone();
    }

    private PaymentOrderStatus(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        PaymentOrderStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
