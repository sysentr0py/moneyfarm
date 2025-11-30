package com.moneyfarm.ds.composables;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SegmentedControl.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002()BÔ\u0001\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007\u0012\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007\u0012\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007\u0012\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0002\b\u0007\u0012\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007\u0012\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007\u0012\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007\u0012\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0002\b\u0007\u0012\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\u0002\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u001e\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001e\u0010\u001bR\u001e\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u001bR\u001e\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b \u0010\u001bR\u001e\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b!\u0010\u001bR\u001e\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\"\u0010\u001bR\u001e\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b#\u0010\u001bR\u001e\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b$\u0010\u001bR\u0013\u0010\u0012\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0013\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b&\u0010\u0018R\u0013\u0010\u0014\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b'\u0010\u0018\u0082\u0001\u0002*+¨\u0006,"}, d2 = {"Lcom/moneyfarm/ds/composables/Variant;", "", "padding", "Landroidx/compose/ui/unit/Dp;", OutlinedTextFieldKt.BorderId, "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/runtime/Composable;", "background", "labelColor", "labelStyle", "Landroidx/compose/ui/text/TextStyle;", "cursorBorder", "cursorBackground", "cursorLabelColor", "cursorLabelStyle", "shape", "Landroidx/compose/ui/graphics/Shape;", "dividerThickness", "dividerPaddingHorizontal", "dividerPaddingVertical", "<init>", "(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FFF)V", "getPadding-D9Ej5fM", "()F", "F", "getBorder", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getBackground", "getLabelColor", "getLabelStyle", "getCursorBorder", "getCursorBackground", "getCursorLabelColor", "getCursorLabelStyle", "getShape", "getDividerThickness-D9Ej5fM", "getDividerPaddingHorizontal-D9Ej5fM", "getDividerPaddingVertical-D9Ej5fM", "Primary", "Secondary", "Lcom/moneyfarm/ds/composables/Variant$Primary;", "Lcom/moneyfarm/ds/composables/Variant$Secondary;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class Variant {
    public static final int $stable = 0;
    private final Function2<Composer, Integer, Color> background;
    private final Function2<Composer, Integer, Color> border;
    private final Function2<Composer, Integer, Color> cursorBackground;
    private final Function2<Composer, Integer, Color> cursorBorder;
    private final Function2<Composer, Integer, Color> cursorLabelColor;
    private final Function2<Composer, Integer, TextStyle> cursorLabelStyle;
    private final float dividerPaddingHorizontal;
    private final float dividerPaddingVertical;
    private final float dividerThickness;
    private final Function2<Composer, Integer, Color> labelColor;
    private final Function2<Composer, Integer, TextStyle> labelStyle;
    private final float padding;
    private final Function2<Composer, Integer, Shape> shape;

    public /* synthetic */ Variant(float f, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, Function2 function27, Function2 function28, Function2 function29, float f2, float f3, float f4, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, function2, function22, function23, function24, function25, function26, function27, function28, function29, f2, f3, f4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Variant(float f, Function2<? super Composer, ? super Integer, Color> border, Function2<? super Composer, ? super Integer, Color> background, Function2<? super Composer, ? super Integer, Color> labelColor, Function2<? super Composer, ? super Integer, TextStyle> labelStyle, Function2<? super Composer, ? super Integer, Color> cursorBorder, Function2<? super Composer, ? super Integer, Color> cursorBackground, Function2<? super Composer, ? super Integer, Color> cursorLabelColor, Function2<? super Composer, ? super Integer, TextStyle> cursorLabelStyle, Function2<? super Composer, ? super Integer, ? extends Shape> shape, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(labelColor, "labelColor");
        Intrinsics.checkNotNullParameter(labelStyle, "labelStyle");
        Intrinsics.checkNotNullParameter(cursorBorder, "cursorBorder");
        Intrinsics.checkNotNullParameter(cursorBackground, "cursorBackground");
        Intrinsics.checkNotNullParameter(cursorLabelColor, "cursorLabelColor");
        Intrinsics.checkNotNullParameter(cursorLabelStyle, "cursorLabelStyle");
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.padding = f;
        this.border = border;
        this.background = background;
        this.labelColor = labelColor;
        this.labelStyle = labelStyle;
        this.cursorBorder = cursorBorder;
        this.cursorBackground = cursorBackground;
        this.cursorLabelColor = cursorLabelColor;
        this.cursorLabelStyle = cursorLabelStyle;
        this.shape = shape;
        this.dividerThickness = f2;
        this.dividerPaddingHorizontal = f3;
        this.dividerPaddingVertical = f4;
    }

    /* renamed from: getPadding-D9Ej5fM, reason: not valid java name and from getter */
    public final float getPadding() {
        return this.padding;
    }

    public final Function2<Composer, Integer, Color> getBorder() {
        return this.border;
    }

    public final Function2<Composer, Integer, Color> getBackground() {
        return this.background;
    }

    public final Function2<Composer, Integer, Color> getLabelColor() {
        return this.labelColor;
    }

    public final Function2<Composer, Integer, TextStyle> getLabelStyle() {
        return this.labelStyle;
    }

    public final Function2<Composer, Integer, Color> getCursorBorder() {
        return this.cursorBorder;
    }

    public final Function2<Composer, Integer, Color> getCursorBackground() {
        return this.cursorBackground;
    }

    public final Function2<Composer, Integer, Color> getCursorLabelColor() {
        return this.cursorLabelColor;
    }

    public final Function2<Composer, Integer, TextStyle> getCursorLabelStyle() {
        return this.cursorLabelStyle;
    }

    public final Function2<Composer, Integer, Shape> getShape() {
        return this.shape;
    }

    /* renamed from: getDividerThickness-D9Ej5fM, reason: not valid java name and from getter */
    public final float getDividerThickness() {
        return this.dividerThickness;
    }

    /* renamed from: getDividerPaddingHorizontal-D9Ej5fM, reason: not valid java name and from getter */
    public final float getDividerPaddingHorizontal() {
        return this.dividerPaddingHorizontal;
    }

    /* renamed from: getDividerPaddingVertical-D9Ej5fM, reason: not valid java name and from getter */
    public final float getDividerPaddingVertical() {
        return this.dividerPaddingVertical;
    }

    /* compiled from: SegmentedControl.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/composables/Variant$Primary;", "Lcom/moneyfarm/ds/composables/Variant;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Primary extends Variant {
        public static final int $stable = 0;
        public static final Primary INSTANCE = new Primary();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Primary)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1284000087;
        }

        public String toString() {
            return "Primary";
        }

        private Primary() {
            super(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Primary.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12234invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12234invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(-1257455491);
                    ComposerKt.sourceInformation(composer, "C63@2694L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1257455491, i, -1, "com.moneyfarm.ds.composables.Variant.Primary.<init>.<anonymous> (SegmentedControl.kt:63)");
                    }
                    long m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12587getRegular0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12587getRegular0d7_KjU;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Primary.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12235invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12235invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(-741935042);
                    ComposerKt.sourceInformation(composer, "C64@2770L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-741935042, i, -1, "com.moneyfarm.ds.composables.Variant.Primary.<init>.<anonymous> (SegmentedControl.kt:64)");
                    }
                    long m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12638getRegular0d7_KjU;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Primary.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12236invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12236invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(-226414593);
                    ComposerKt.sourceInformation(composer, "C65@2840L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-226414593, i, -1, "com.moneyfarm.ds.composables.Variant.Primary.<init>.<anonymous> (SegmentedControl.kt:65)");
                    }
                    long m12666getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12666getRegular0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12666getRegular0d7_KjU;
                }
            }, new Function2() { // from class: com.moneyfarm.ds.composables.Variant$Primary$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    TextStyle _init_$lambda$0;
                    _init_$lambda$0 = Variant.Primary._init_$lambda$0((Composer) obj, ((Integer) obj2).intValue());
                    return _init_$lambda$0;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Primary.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12237invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12237invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(804626305);
                    ComposerKt.sourceInformation(composer, "C67@2968L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(804626305, i, -1, "com.moneyfarm.ds.composables.Variant.Primary.<init>.<anonymous> (SegmentedControl.kt:67)");
                    }
                    long m12399getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getToken().getSecondary().m12399getRegular0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12399getRegular0d7_KjU;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Primary.6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12238invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12238invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(1320146754);
                    ComposerKt.sourceInformation(composer, "C68@3053L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1320146754, i, -1, "com.moneyfarm.ds.composables.Variant.Primary.<init>.<anonymous> (SegmentedControl.kt:68)");
                    }
                    long m12399getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getToken().getSecondary().m12399getRegular0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12399getRegular0d7_KjU;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Primary.7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12239invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12239invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(1835667203);
                    ComposerKt.sourceInformation(composer, "C69@3138L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1835667203, i, -1, "com.moneyfarm.ds.composables.Variant.Primary.<init>.<anonymous> (SegmentedControl.kt:69)");
                    }
                    long m12383getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getOnToken().getSecondary().m12383getRegular0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12383getRegular0d7_KjU;
                }
            }, new Function2() { // from class: com.moneyfarm.ds.composables.Variant$Primary$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    TextStyle _init_$lambda$1;
                    _init_$lambda$1 = Variant.Primary._init_$lambda$1((Composer) obj, ((Integer) obj2).intValue());
                    return _init_$lambda$1;
                }
            }, new Function2() { // from class: com.moneyfarm.ds.composables.Variant$Primary$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Shape _init_$lambda$2;
                    _init_$lambda$2 = Variant.Primary._init_$lambda$2((Composer) obj, ((Integer) obj2).intValue());
                    return _init_$lambda$2;
                }
            }, Dp.m8848constructorimpl(1), Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), Dp.m8848constructorimpl(0), null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle _init_$lambda$0(Composer composer, int i) {
            composer.startReplaceGroup(1164390113);
            ComposerKt.sourceInformation(composer, "C66@2907L10:SegmentedControl.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1164390113, i, -1, "com.moneyfarm.ds.composables.Variant.Primary.<init>.<anonymous> (SegmentedControl.kt:66)");
            }
            TextStyle label3 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getLabel3();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return label3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle _init_$lambda$1(Composer composer, int i) {
            composer.startReplaceGroup(-1068495387);
            ComposerKt.sourceInformation(composer, "C70@3225L10:SegmentedControl.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1068495387, i, -1, "com.moneyfarm.ds.composables.Variant.Primary.<init>.<anonymous> (SegmentedControl.kt:70)");
            }
            TextStyle label3 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getLabel3();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return label3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Shape _init_$lambda$2(Composer composer, int i) {
            composer.startReplaceGroup(-722069309);
            ComposerKt.sourceInformation(composer, "C71@3279L6:SegmentedControl.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-722069309, i, -1, "com.moneyfarm.ds.composables.Variant.Primary.<init>.<anonymous> (SegmentedControl.kt:71)");
            }
            CornerBasedShape medium = MoneyfarmTheme.INSTANCE.getShapes(composer, 6).getMedium();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return medium;
        }
    }

    /* compiled from: SegmentedControl.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/composables/Variant$Secondary;", "Lcom/moneyfarm/ds/composables/Variant;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Secondary extends Variant {
        public static final int $stable = 0;
        public static final Secondary INSTANCE = new Secondary();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Secondary)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2001851511;
        }

        public String toString() {
            return "Secondary";
        }

        private Secondary() {
            super(Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Secondary.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12241invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12241invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(-481184017);
                    ComposerKt.sourceInformation(composer, "C79@3540L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-481184017, i, -1, "com.moneyfarm.ds.composables.Variant.Secondary.<init>.<anonymous> (SegmentedControl.kt:79)");
                    }
                    long m12586getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12586getLightest0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12586getLightest0d7_KjU;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Secondary.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12242invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12242invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(1012728432);
                    ComposerKt.sourceInformation(composer, "C80@3617L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1012728432, i, -1, "com.moneyfarm.ds.composables.Variant.Secondary.<init>.<anonymous> (SegmentedControl.kt:80)");
                    }
                    long m12586getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12586getLightest0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12586getLightest0d7_KjU;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Secondary.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12243invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12243invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(-1788326415);
                    ComposerKt.sourceInformation(composer, "C81@3694L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1788326415, i, -1, "com.moneyfarm.ds.composables.Variant.Secondary.<init>.<anonymous> (SegmentedControl.kt:81)");
                    }
                    long m12661getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12661getLight0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12661getLight0d7_KjU;
                }
            }, new Function2() { // from class: com.moneyfarm.ds.composables.Variant$Secondary$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    TextStyle _init_$lambda$0;
                    _init_$lambda$0 = Variant.Secondary._init_$lambda$0((Composer) obj, ((Integer) obj2).intValue());
                    return _init_$lambda$0;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Secondary.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12244invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12244invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(1199498483);
                    ComposerKt.sourceInformation(composer, "C83@3821L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1199498483, i, -1, "com.moneyfarm.ds.composables.Variant.Secondary.<init>.<anonymous> (SegmentedControl.kt:83)");
                    }
                    long m12585getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12585getLight0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12585getLight0d7_KjU;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Secondary.6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12245invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12245invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(-1601556364);
                    ComposerKt.sourceInformation(composer, "C84@3901L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1601556364, i, -1, "com.moneyfarm.ds.composables.Variant.Secondary.<init>.<anonymous> (SegmentedControl.kt:84)");
                    }
                    long m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12638getRegular0d7_KjU;
                }
            }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.Variant.Secondary.7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m12246invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12246invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(-107643915);
                    ComposerKt.sourceInformation(composer, "C85@3977L6:SegmentedControl.kt#o4hur0");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-107643915, i, -1, "com.moneyfarm.ds.composables.Variant.Secondary.<init>.<anonymous> (SegmentedControl.kt:85)");
                    }
                    long m12666getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12666getRegular0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12666getRegular0d7_KjU;
                }
            }, new Function2() { // from class: com.moneyfarm.ds.composables.Variant$Secondary$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    TextStyle _init_$lambda$1;
                    _init_$lambda$1 = Variant.Secondary._init_$lambda$1((Composer) obj, ((Integer) obj2).intValue());
                    return _init_$lambda$1;
                }
            }, new Function2() { // from class: com.moneyfarm.ds.composables.Variant$Secondary$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Shape _init_$lambda$2;
                    _init_$lambda$2 = Variant.Secondary._init_$lambda$2((Composer) obj, ((Integer) obj2).intValue());
                    return _init_$lambda$2;
                }
            }, Dp.m8848constructorimpl(1), Dp.m8848constructorimpl(0), Dp.m8848constructorimpl(6), null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle _init_$lambda$0(Composer composer, int i) {
            composer.startReplaceGroup(-959833005);
            ComposerKt.sourceInformation(composer, "C82@3759L10:SegmentedControl.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-959833005, i, -1, "com.moneyfarm.ds.composables.Variant.Secondary.<init>.<anonymous> (SegmentedControl.kt:82)");
            }
            TextStyle footer1 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getFooter1();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return footer1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle _init_$lambda$1(Composer composer, int i) {
            composer.startReplaceGroup(720849495);
            ComposerKt.sourceInformation(composer, "C86@4050L10:SegmentedControl.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(720849495, i, -1, "com.moneyfarm.ds.composables.Variant.Secondary.<init>.<anonymous> (SegmentedControl.kt:86)");
            }
            TextStyle label3 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getLabel3();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return label3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Shape _init_$lambda$2(Composer composer, int i) {
            composer.startReplaceGroup(-1371138635);
            ComposerKt.sourceInformation(composer, "C87@4104L6:SegmentedControl.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1371138635, i, -1, "com.moneyfarm.ds.composables.Variant.Secondary.<init>.<anonymous> (SegmentedControl.kt:87)");
            }
            CornerBasedShape medium = MoneyfarmTheme.INSTANCE.getShapes(composer, 6).getMedium();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return medium;
        }
    }
}
