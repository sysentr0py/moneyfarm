package com.moneyfarm.sections.guidedjourney.shared;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.InvestmentTypeKt;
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
/* compiled from: Illustration.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/Illustration;", "", "<init>", "(Ljava/lang/String;I)V", "GIA", "GIA_CASH", "GIA_SHARE_INVESTING_IT", "ISA", "ISA_CASH", "JISA", "LIFE_INSURANCE", "PIP", "SIPP", "SIPP_TRANSFER", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public final class Illustration {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Illustration[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerializedName(InvestmentTypeKt.GIA_KEY)
    @SerialName(InvestmentTypeKt.GIA_KEY)
    public static final Illustration GIA = new Illustration("GIA", 0);

    @SerializedName("gia-cash")
    @SerialName("gia-cash")
    public static final Illustration GIA_CASH = new Illustration("GIA_CASH", 1);

    @SerializedName("gia-share-investing-it")
    @SerialName("gia-share-investing-it")
    public static final Illustration GIA_SHARE_INVESTING_IT = new Illustration("GIA_SHARE_INVESTING_IT", 2);

    @SerializedName(InvestmentTypeKt.ISA_KEY)
    @SerialName(InvestmentTypeKt.ISA_KEY)
    public static final Illustration ISA = new Illustration("ISA", 3);

    @SerializedName("isa-cash")
    @SerialName("isa-cash")
    public static final Illustration ISA_CASH = new Illustration("ISA_CASH", 4);

    @SerializedName(InvestmentTypeKt.JISA_KEY)
    @SerialName(InvestmentTypeKt.JISA_KEY)
    public static final Illustration JISA = new Illustration("JISA", 5);

    @SerializedName("life-insurance")
    @SerialName("life-insurance")
    public static final Illustration LIFE_INSURANCE = new Illustration("LIFE_INSURANCE", 6);

    @SerializedName(InvestmentTypeKt.PIP_KEY)
    @SerialName(InvestmentTypeKt.PIP_KEY)
    public static final Illustration PIP = new Illustration("PIP", 7);

    @SerializedName(InvestmentTypeKt.SIPP_KEY)
    @SerialName(InvestmentTypeKt.SIPP_KEY)
    public static final Illustration SIPP = new Illustration("SIPP", 8);

    @SerializedName("sipp-transfer")
    @SerialName("sipp-transfer")
    public static final Illustration SIPP_TRANSFER = new Illustration("SIPP_TRANSFER", 9);

    private static final /* synthetic */ Illustration[] $values() {
        return new Illustration[]{GIA, GIA_CASH, GIA_SHARE_INVESTING_IT, ISA, ISA_CASH, JISA, LIFE_INSURANCE, PIP, SIPP, SIPP_TRANSFER};
    }

    public static EnumEntries<Illustration> getEntries() {
        return $ENTRIES;
    }

    public static Illustration valueOf(String str) {
        return (Illustration) Enum.valueOf(Illustration.class, str);
    }

    public static Illustration[] values() {
        return (Illustration[]) $VALUES.clone();
    }

    /* compiled from: Illustration.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/Illustration$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/guidedjourney/shared/Illustration;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) Illustration.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Illustration> serializer() {
            return get$cachedSerializer();
        }
    }

    private Illustration(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.sections.guidedjourney.shared.Illustration", values(), new String[]{InvestmentTypeKt.GIA_KEY, "gia-cash", "gia-share-investing-it", InvestmentTypeKt.ISA_KEY, "isa-cash", InvestmentTypeKt.JISA_KEY, "life-insurance", InvestmentTypeKt.PIP_KEY, InvestmentTypeKt.SIPP_KEY, "sipp-transfer"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null}, null);
    }

    static {
        Illustration[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.shared.Illustration$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = Illustration._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });
    }
}
