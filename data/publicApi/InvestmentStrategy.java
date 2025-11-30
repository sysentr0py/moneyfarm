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
/* compiled from: InvestmentStrategy.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \r2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/publicApi/InvestmentStrategy;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Discretionary", "Advisory", "AdviceAndExecution", "XO", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class InvestmentStrategy implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvestmentStrategy[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    @SerializedName(InvestmentStrategyKt.ADVICE_AND_EXECUTION_KEY)
    @SerialName(InvestmentStrategyKt.ADVICE_AND_EXECUTION_KEY)
    public static final InvestmentStrategy AdviceAndExecution;

    @SerializedName(InvestmentStrategyKt.ADVISORY_KEY)
    @SerialName(InvestmentStrategyKt.ADVISORY_KEY)
    public static final InvestmentStrategy Advisory;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final InvestmentStrategy DEFAULT;

    @SerializedName(InvestmentStrategyKt.DISCRETIONARY_KEY)
    @SerialName(InvestmentStrategyKt.DISCRETIONARY_KEY)
    public static final InvestmentStrategy Discretionary;

    @SerializedName(InvestmentStrategyKt.XO_KEY)
    @SerialName(InvestmentStrategyKt.XO_KEY)
    public static final InvestmentStrategy XO;
    private final String key;

    private static final /* synthetic */ InvestmentStrategy[] $values() {
        return new InvestmentStrategy[]{Discretionary, Advisory, AdviceAndExecution, XO};
    }

    public static EnumEntries<InvestmentStrategy> getEntries() {
        return $ENTRIES;
    }

    public static InvestmentStrategy valueOf(String str) {
        return (InvestmentStrategy) Enum.valueOf(InvestmentStrategy.class, str);
    }

    public static InvestmentStrategy[] values() {
        return (InvestmentStrategy[]) $VALUES.clone();
    }

    private InvestmentStrategy(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        InvestmentStrategy investmentStrategy = new InvestmentStrategy("Discretionary", 0, InvestmentStrategyKt.DISCRETIONARY_KEY);
        Discretionary = investmentStrategy;
        Advisory = new InvestmentStrategy("Advisory", 1, InvestmentStrategyKt.ADVISORY_KEY);
        AdviceAndExecution = new InvestmentStrategy("AdviceAndExecution", 2, InvestmentStrategyKt.ADVICE_AND_EXECUTION_KEY);
        XO = new InvestmentStrategy("XO", 3, InvestmentStrategyKt.XO_KEY);
        InvestmentStrategy[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        DEFAULT = investmentStrategy;
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.InvestmentStrategy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = InvestmentStrategy._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });
    }

    /* compiled from: InvestmentStrategy.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/publicApi/InvestmentStrategy$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/moneyfarm/data/publicApi/InvestmentStrategy;", "getDEFAULT", "()Lcom/moneyfarm/data/publicApi/InvestmentStrategy;", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) InvestmentStrategy.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<InvestmentStrategy> serializer() {
            return get$cachedSerializer();
        }

        public final InvestmentStrategy getDEFAULT() {
            return InvestmentStrategy.DEFAULT;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.InvestmentStrategy", values(), new String[]{InvestmentStrategyKt.DISCRETIONARY_KEY, InvestmentStrategyKt.ADVISORY_KEY, InvestmentStrategyKt.ADVICE_AND_EXECUTION_KEY, InvestmentStrategyKt.XO_KEY}, new Annotation[][]{null, null, null, null}, null);
    }
}
