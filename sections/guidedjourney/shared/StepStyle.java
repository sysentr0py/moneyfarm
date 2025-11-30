package com.moneyfarm.sections.guidedjourney.shared;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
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
/* compiled from: StepStyle.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Collection", "Form", "Info", "Recommendation", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public final class StepStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StepStyle[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerializedName("collection")
    @SerialName("collection")
    public static final StepStyle Collection = new StepStyle("Collection", 0);

    @SerializedName("form")
    @SerialName("form")
    public static final StepStyle Form = new StepStyle("Form", 1);

    @SerializedName("info")
    @SerialName("info")
    public static final StepStyle Info = new StepStyle("Info", 2);

    @SerializedName(NotificationCompat.CATEGORY_RECOMMENDATION)
    @SerialName(NotificationCompat.CATEGORY_RECOMMENDATION)
    public static final StepStyle Recommendation = new StepStyle("Recommendation", 3);

    private static final /* synthetic */ StepStyle[] $values() {
        return new StepStyle[]{Collection, Form, Info, Recommendation};
    }

    public static EnumEntries<StepStyle> getEntries() {
        return $ENTRIES;
    }

    public static StepStyle valueOf(String str) {
        return (StepStyle) Enum.valueOf(StepStyle.class, str);
    }

    public static StepStyle[] values() {
        return (StepStyle[]) $VALUES.clone();
    }

    /* compiled from: StepStyle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) StepStyle.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<StepStyle> serializer() {
            return get$cachedSerializer();
        }
    }

    private StepStyle(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.sections.guidedjourney.shared.StepStyle", values(), new String[]{"collection", "form", "info", NotificationCompat.CATEGORY_RECOMMENDATION}, new Annotation[][]{null, null, null, null}, null);
    }

    static {
        StepStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.shared.StepStyle$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = StepStyle._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });
    }
}
