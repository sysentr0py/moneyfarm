package com.moneyfarm.domain.entities.user.taxRelief;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TaxReliefDocument.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentStatus;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "PENDING", "COMPLETED", "EXPIRATION_GRACE_PERIOD_STARTED", "EXPIRATION_GRACE_PERIOD_ENDED", "NOT_ELIGIBLE", "INVALID", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TaxReliefDocumentStatus implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TaxReliefDocumentStatus[] $VALUES;
    private final String key;
    public static final TaxReliefDocumentStatus PENDING = new TaxReliefDocumentStatus("PENDING", 0, "pending");
    public static final TaxReliefDocumentStatus COMPLETED = new TaxReliefDocumentStatus("COMPLETED", 1, "completed");
    public static final TaxReliefDocumentStatus EXPIRATION_GRACE_PERIOD_STARTED = new TaxReliefDocumentStatus("EXPIRATION_GRACE_PERIOD_STARTED", 2, "expiration-grace-period-started");
    public static final TaxReliefDocumentStatus EXPIRATION_GRACE_PERIOD_ENDED = new TaxReliefDocumentStatus("EXPIRATION_GRACE_PERIOD_ENDED", 3, "expiration-grace-period-ended");
    public static final TaxReliefDocumentStatus NOT_ELIGIBLE = new TaxReliefDocumentStatus("NOT_ELIGIBLE", 4, "not-eligible");
    public static final TaxReliefDocumentStatus INVALID = new TaxReliefDocumentStatus("INVALID", 5, "");

    private static final /* synthetic */ TaxReliefDocumentStatus[] $values() {
        return new TaxReliefDocumentStatus[]{PENDING, COMPLETED, EXPIRATION_GRACE_PERIOD_STARTED, EXPIRATION_GRACE_PERIOD_ENDED, NOT_ELIGIBLE, INVALID};
    }

    public static EnumEntries<TaxReliefDocumentStatus> getEntries() {
        return $ENTRIES;
    }

    public static TaxReliefDocumentStatus valueOf(String str) {
        return (TaxReliefDocumentStatus) Enum.valueOf(TaxReliefDocumentStatus.class, str);
    }

    public static TaxReliefDocumentStatus[] values() {
        return (TaxReliefDocumentStatus[]) $VALUES.clone();
    }

    private TaxReliefDocumentStatus(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        TaxReliefDocumentStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
