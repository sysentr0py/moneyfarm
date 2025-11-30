package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Product.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0087\u0081\u0002\u0018\u0000 \u00162\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/data/publicApi/Product;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "GiaAdviceAndExecution", "GiaAdvisory", "GiaDiscretionary", "GiaExecutionOnly", "IsaCash", "IsaDiscretionary", "IsaExecutionOnly", "JisaDiscretionary", "LifeInsuranceDiscretionary", "PipDiscretionary", "SIPPDiscretionary", "SIPPDiscretionaryV2", "SIPPDiscretionaryV2FAD", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class Product implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Product[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerializedName("gia-advice-and-execution")
    @SerialName("gia-advice-and-execution")
    public static final Product GiaAdviceAndExecution = new Product("GiaAdviceAndExecution", 0, "gia-advice-and-execution");

    @SerializedName("gia-advisory")
    @SerialName("gia-advisory")
    public static final Product GiaAdvisory = new Product("GiaAdvisory", 1, "gia-advisory");

    @SerializedName("gia-discretionary")
    @SerialName("gia-discretionary")
    public static final Product GiaDiscretionary = new Product("GiaDiscretionary", 2, "gia-discretionary");

    @SerializedName("gia-execution-only")
    @SerialName("gia-execution-only")
    public static final Product GiaExecutionOnly = new Product("GiaExecutionOnly", 3, "gia-execution-only");

    @SerializedName("isa-cash")
    @SerialName("isa-cash")
    public static final Product IsaCash = new Product("IsaCash", 4, "isa-cash");

    @SerializedName("isa-discretionary")
    @SerialName("isa-discretionary")
    public static final Product IsaDiscretionary = new Product("IsaDiscretionary", 5, "isa-discretionary");

    @SerializedName("isa-execution-only")
    @SerialName("isa-execution-only")
    public static final Product IsaExecutionOnly = new Product("IsaExecutionOnly", 6, "isa-execution-only");

    @SerializedName("jisa-discretionary")
    @SerialName("jisa-discretionary")
    public static final Product JisaDiscretionary = new Product("JisaDiscretionary", 7, "jisa-discretionary");

    @SerializedName("life-insurance-discretionary")
    @SerialName("life-insurance-discretionary")
    public static final Product LifeInsuranceDiscretionary = new Product("LifeInsuranceDiscretionary", 8, "life-insurance-discretionary");

    @SerializedName("pip-discretionary")
    @SerialName("pip-discretionary")
    public static final Product PipDiscretionary = new Product("PipDiscretionary", 9, "pip-discretionary");

    @SerializedName("sipp-discretionary")
    @SerialName("sipp-discretionary")
    public static final Product SIPPDiscretionary = new Product("SIPPDiscretionary", 10, "sipp-discretionary");

    @SerializedName("sipp-discretionary-v2")
    @SerialName("sipp-discretionary-v2")
    public static final Product SIPPDiscretionaryV2 = new Product("SIPPDiscretionaryV2", 11, "sipp-discretionary-v2");

    @SerializedName("sipp-discretionary-v2-fad")
    @SerialName("sipp-discretionary-v2-fad")
    public static final Product SIPPDiscretionaryV2FAD = new Product("SIPPDiscretionaryV2FAD", 12, "sipp-discretionary-v2-fad");
    private final String key;

    private static final /* synthetic */ Product[] $values() {
        return new Product[]{GiaAdviceAndExecution, GiaAdvisory, GiaDiscretionary, GiaExecutionOnly, IsaCash, IsaDiscretionary, IsaExecutionOnly, JisaDiscretionary, LifeInsuranceDiscretionary, PipDiscretionary, SIPPDiscretionary, SIPPDiscretionaryV2, SIPPDiscretionaryV2FAD};
    }

    public static EnumEntries<Product> getEntries() {
        return $ENTRIES;
    }

    public static Product valueOf(String str) {
        return (Product) Enum.valueOf(Product.class, str);
    }

    public static Product[] values() {
        return (Product[]) $VALUES.clone();
    }

    /* compiled from: Product.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Product$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Product;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) Product.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Product> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Product", values(), new String[]{"gia-advice-and-execution", "gia-advisory", "gia-discretionary", "gia-execution-only", "isa-cash", "isa-discretionary", "isa-execution-only", "jisa-discretionary", "life-insurance-discretionary", "pip-discretionary", "sipp-discretionary", "sipp-discretionary-v2", "sipp-discretionary-v2-fad"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }

    private Product(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        Product[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Product$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = Product._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });
    }
}
