package com.moneyfarm.domain.entities.product;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductEntity.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/domain/entities/product/ProductEntity;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "GiaAdviceAndExecution", "GiaAdvisory", "GiaDiscretionary", "GiaExecutionOnly", "IsaCash", "IsaDiscretionary", "IsaExecutionOnly", "JisaDiscretionary", "LifeInsuranceDiscretionary", "PipDiscretionary", "SIPPDiscretionary", "SIPPDiscretionaryV2", "SIPPDiscretionaryV2FAD", "Unknown", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ProductEntity implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProductEntity[] $VALUES;
    public static final ProductEntity GiaAdviceAndExecution = new ProductEntity("GiaAdviceAndExecution", 0, "gia-advice-and-execution");
    public static final ProductEntity GiaAdvisory = new ProductEntity("GiaAdvisory", 1, "gia-advisory");
    public static final ProductEntity GiaDiscretionary = new ProductEntity("GiaDiscretionary", 2, "gia-discretionary");
    public static final ProductEntity GiaExecutionOnly = new ProductEntity("GiaExecutionOnly", 3, "gia-execution-only");
    public static final ProductEntity IsaCash = new ProductEntity("IsaCash", 4, "isa-cash");
    public static final ProductEntity IsaDiscretionary = new ProductEntity("IsaDiscretionary", 5, "isa-discretionary");
    public static final ProductEntity IsaExecutionOnly = new ProductEntity("IsaExecutionOnly", 6, "isa-execution-only");
    public static final ProductEntity JisaDiscretionary = new ProductEntity("JisaDiscretionary", 7, "jisa-discretionary");
    public static final ProductEntity LifeInsuranceDiscretionary = new ProductEntity("LifeInsuranceDiscretionary", 8, "life-insurance-discretionary");
    public static final ProductEntity PipDiscretionary = new ProductEntity("PipDiscretionary", 9, "pip-discretionary");
    public static final ProductEntity SIPPDiscretionary = new ProductEntity("SIPPDiscretionary", 10, "sipp-discretionary");
    public static final ProductEntity SIPPDiscretionaryV2 = new ProductEntity("SIPPDiscretionaryV2", 11, "sipp-discretionary-v2");
    public static final ProductEntity SIPPDiscretionaryV2FAD = new ProductEntity("SIPPDiscretionaryV2FAD", 12, "sipp-discretionary-v2-fad");
    public static final ProductEntity Unknown = new ProductEntity("Unknown", 13, "unknown");
    private final String key;

    private static final /* synthetic */ ProductEntity[] $values() {
        return new ProductEntity[]{GiaAdviceAndExecution, GiaAdvisory, GiaDiscretionary, GiaExecutionOnly, IsaCash, IsaDiscretionary, IsaExecutionOnly, JisaDiscretionary, LifeInsuranceDiscretionary, PipDiscretionary, SIPPDiscretionary, SIPPDiscretionaryV2, SIPPDiscretionaryV2FAD, Unknown};
    }

    public static EnumEntries<ProductEntity> getEntries() {
        return $ENTRIES;
    }

    public static ProductEntity valueOf(String str) {
        return (ProductEntity) Enum.valueOf(ProductEntity.class, str);
    }

    public static ProductEntity[] values() {
        return (ProductEntity[]) $VALUES.clone();
    }

    private ProductEntity(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        ProductEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
