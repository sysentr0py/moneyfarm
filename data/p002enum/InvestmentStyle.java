package com.moneyfarm.data.p002enum;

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
/* compiled from: InvestmentStyle.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/enum/InvestmentStyle;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Cash", "Classic", "CustomBlend", "ESG", "Thematic", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class InvestmentStyle implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvestmentStyle[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    @SerializedName(InvestmentStyleKt.CASH_KEY)
    @SerialName(InvestmentStyleKt.CASH_KEY)
    public static final InvestmentStyle Cash = new InvestmentStyle("Cash", 0, InvestmentStyleKt.CASH_KEY);

    @SerializedName(InvestmentStyleKt.CLASSIC_KEY)
    @SerialName(InvestmentStyleKt.CLASSIC_KEY)
    public static final InvestmentStyle Classic;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerializedName(InvestmentStyleKt.CUSTOM_BLEND_KEY)
    @SerialName(InvestmentStyleKt.CUSTOM_BLEND_KEY)
    public static final InvestmentStyle CustomBlend;
    private static final InvestmentStyle DEFAULT;

    @SerializedName(InvestmentStyleKt.ESG_KEY)
    @SerialName(InvestmentStyleKt.ESG_KEY)
    public static final InvestmentStyle ESG;

    @SerializedName(InvestmentStyleKt.THEMATIC_KEY)
    @SerialName(InvestmentStyleKt.THEMATIC_KEY)
    public static final InvestmentStyle Thematic;
    private final String key;

    private static final /* synthetic */ InvestmentStyle[] $values() {
        return new InvestmentStyle[]{Cash, Classic, CustomBlend, ESG, Thematic};
    }

    public static EnumEntries<InvestmentStyle> getEntries() {
        return $ENTRIES;
    }

    public static InvestmentStyle valueOf(String str) {
        return (InvestmentStyle) Enum.valueOf(InvestmentStyle.class, str);
    }

    public static InvestmentStyle[] values() {
        return (InvestmentStyle[]) $VALUES.clone();
    }

    private InvestmentStyle(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        InvestmentStyle investmentStyle = new InvestmentStyle("Classic", 1, InvestmentStyleKt.CLASSIC_KEY);
        Classic = investmentStyle;
        CustomBlend = new InvestmentStyle("CustomBlend", 2, InvestmentStyleKt.CUSTOM_BLEND_KEY);
        ESG = new InvestmentStyle("ESG", 3, InvestmentStyleKt.ESG_KEY);
        Thematic = new InvestmentStyle("Thematic", 4, InvestmentStyleKt.THEMATIC_KEY);
        InvestmentStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        DEFAULT = investmentStyle;
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.enum.InvestmentStyle$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = InvestmentStyle._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });
    }

    /* compiled from: InvestmentStyle.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/enum/InvestmentStyle$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "getDEFAULT", "()Lcom/moneyfarm/data/enum/InvestmentStyle;", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) InvestmentStyle.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<InvestmentStyle> serializer() {
            return get$cachedSerializer();
        }

        public final InvestmentStyle getDEFAULT() {
            return InvestmentStyle.DEFAULT;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.enum.InvestmentStyle", values(), new String[]{InvestmentStyleKt.CASH_KEY, InvestmentStyleKt.CLASSIC_KEY, InvestmentStyleKt.CUSTOM_BLEND_KEY, InvestmentStyleKt.ESG_KEY, InvestmentStyleKt.THEMATIC_KEY}, new Annotation[][]{null, null, null, null, null}, null);
    }
}
