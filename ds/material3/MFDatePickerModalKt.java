package com.moneyfarm.ds.material3;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DatePickerKt;
import androidx.compose.material3.DatePickerState;
import androidx.compose.material3.SelectableDates;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MFDatePickerModal.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aY\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"MFDatePickerModal", "", "confirmButtonText", "", "dismissButtonText", "minDate", "", "maxDate", "onDateSelected", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "designSystem-material3_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MFDatePickerModalKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MFDatePickerModal$lambda$7(String str, String str2, Long l, Long l2, Function1 function1, Function0 function0, int i, int i2, Composer composer, int i3) {
        MFDatePickerModal(str, str2, l, l2, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MFDatePickerModal(final String confirmButtonText, final String dismissButtonText, Long l, Long l2, final Function1<? super Long, Unit> onDateSelected, final Function0<Unit> onDismiss, Composer composer, final int i, final int i2) {
        int i3;
        Long l3;
        int i4;
        Long l4;
        final Long l5;
        final Long l6;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
        Intrinsics.checkNotNullParameter(dismissButtonText, "dismissButtonText");
        Intrinsics.checkNotNullParameter(onDateSelected, "onDateSelected");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(925625565);
        ComposerKt.sourceInformation(startRestartGroup, "C(MFDatePickerModal)N(confirmButtonText,dismissButtonText,minDate,maxDate,onDateSelected,onDismiss)32@1403L58,36@1547L184,43@1757L111,48@1875L51,34@1467L459:MFDatePickerModal.kt#txtgha");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(confirmButtonText) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(dismissButtonText) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            l3 = l;
            i3 |= startRestartGroup.changed(l3) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                l4 = l2;
                i3 |= startRestartGroup.changed(l4) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(onDateSelected) ? 16384 : 8192;
                }
                if ((196608 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(onDismiss) ? 131072 : 65536;
                }
                if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    l5 = l3;
                    l6 = l4;
                } else {
                    final Long l7 = i5 != 0 ? null : l3;
                    final Long l8 = i4 != 0 ? null : l4;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(925625565, i3, -1, "com.moneyfarm.ds.material3.MFDatePickerModal (MFDatePickerModal.kt:13)");
                    }
                    l5 = l7;
                    Long l9 = l8;
                    final DatePickerState m3042rememberDatePickerStateEU0dCGE = DatePickerKt.m3042rememberDatePickerStateEU0dCGE(null, null, null, 0, new SelectableDates() { // from class: com.moneyfarm.ds.material3.MFDatePickerModalKt$MFDatePickerModal$selectableDates$1
                        @Override // androidx.compose.material3.SelectableDates
                        public boolean isSelectableYear(int year) {
                            return true;
                        }

                        @Override // androidx.compose.material3.SelectableDates
                        public boolean isSelectableDate(long utcTimeMillis) {
                            Long l10 = l7;
                            if (l10 != null && utcTimeMillis < l10.longValue()) {
                                return false;
                            }
                            Long l11 = l8;
                            return l11 == null || utcTimeMillis <= l11.longValue();
                        }
                    }, startRestartGroup, 0, 15);
                    DatePickerDialog_androidKt.m3024DatePickerDialogGmEhDVc(onDismiss, ComposableLambdaKt.rememberComposableLambda(1086325743, true, new Function2() { // from class: com.moneyfarm.ds.material3.MFDatePickerModalKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit MFDatePickerModal$lambda$3;
                            MFDatePickerModal$lambda$3 = MFDatePickerModalKt.MFDatePickerModal$lambda$3(Function1.this, m3042rememberDatePickerStateEU0dCGE, confirmButtonText, (Composer) obj, ((Integer) obj2).intValue());
                            return MFDatePickerModal$lambda$3;
                        }
                    }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1762060687, true, new Function2() { // from class: com.moneyfarm.ds.material3.MFDatePickerModalKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit MFDatePickerModal$lambda$5;
                            MFDatePickerModal$lambda$5 = MFDatePickerModalKt.MFDatePickerModal$lambda$5(Function0.this, dismissButtonText, (Composer) obj, ((Integer) obj2).intValue());
                            return MFDatePickerModal$lambda$5;
                        }
                    }, startRestartGroup, 54), null, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(1030232134, true, new Function3() { // from class: com.moneyfarm.ds.material3.MFDatePickerModalKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit MFDatePickerModal$lambda$6;
                            MFDatePickerModal$lambda$6 = MFDatePickerModalKt.MFDatePickerModal$lambda$6(DatePickerState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return MFDatePickerModal$lambda$6;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ((i3 >> 15) & 14) | 100666416, 244);
                    startRestartGroup = startRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    l6 = l9;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.material3.MFDatePickerModalKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit MFDatePickerModal$lambda$7;
                            MFDatePickerModal$lambda$7 = MFDatePickerModalKt.MFDatePickerModal$lambda$7(confirmButtonText, dismissButtonText, l5, l6, onDateSelected, onDismiss, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return MFDatePickerModal$lambda$7;
                        }
                    });
                    return;
                }
                return;
            }
            l4 = l2;
            if ((i & 24576) == 0) {
            }
            if ((196608 & i) == 0) {
            }
            if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        l3 = l;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        l4 = l2;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MFDatePickerModal$lambda$3(final Function1 function1, final DatePickerState datePickerState, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C37@1582L82,39@1666L55,37@1561L160:MFDatePickerModal.kt#txtgha");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1086325743, i, -1, "com.moneyfarm.ds.material3.MFDatePickerModal.<anonymous> (MFDatePickerModal.kt:37)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 281987297, "CC(remember):MFDatePickerModal.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(datePickerState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.material3.MFDatePickerModalKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit MFDatePickerModal$lambda$3$lambda$1$lambda$0;
                        MFDatePickerModal$lambda$3$lambda$1$lambda$0 = MFDatePickerModalKt.MFDatePickerModal$lambda$3$lambda$1$lambda$0(Function1.this, datePickerState);
                        return MFDatePickerModal$lambda$3$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1792582740, true, new Function3() { // from class: com.moneyfarm.ds.material3.MFDatePickerModalKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit MFDatePickerModal$lambda$3$lambda$2;
                    MFDatePickerModal$lambda$3$lambda$2 = MFDatePickerModalKt.MFDatePickerModal$lambda$3$lambda$2(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return MFDatePickerModal$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MFDatePickerModal$lambda$3$lambda$1$lambda$0(Function1 function1, DatePickerState datePickerState) {
        function1.invoke(datePickerState.getSelectedDateMillis());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MFDatePickerModal$lambda$3$lambda$2(String str, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C40@1684L23:MFDatePickerModal.kt#txtgha");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1792582740, i, -1, "com.moneyfarm.ds.material3.MFDatePickerModal.<anonymous>.<anonymous> (MFDatePickerModal.kt:40)");
            }
            TextKt.m3973TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MFDatePickerModal$lambda$5(Function0 function0, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@1803L55,44@1771L87:MFDatePickerModal.kt#txtgha");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1762060687, i, -1, "com.moneyfarm.ds.material3.MFDatePickerModal.<anonymous> (MFDatePickerModal.kt:44)");
            }
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-346001874, true, new Function3() { // from class: com.moneyfarm.ds.material3.MFDatePickerModalKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit MFDatePickerModal$lambda$5$lambda$4;
                    MFDatePickerModal$lambda$5$lambda$4 = MFDatePickerModalKt.MFDatePickerModal$lambda$5$lambda$4(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return MFDatePickerModal$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MFDatePickerModal$lambda$5$lambda$4(String str, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C45@1821L23:MFDatePickerModal.kt#txtgha");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-346001874, i, -1, "com.moneyfarm.ds.material3.MFDatePickerModal.<anonymous>.<anonymous> (MFDatePickerModal.kt:45)");
            }
            TextKt.m3973TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MFDatePickerModal$lambda$6(DatePickerState datePickerState, ColumnScope DatePickerDialog, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DatePickerDialog, "$this$DatePickerDialog");
        ComposerKt.sourceInformation(composer, "C49@1885L35:MFDatePickerModal.kt#txtgha");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1030232134, i, -1, "com.moneyfarm.ds.material3.MFDatePickerModal.<anonymous> (MFDatePickerModal.kt:49)");
            }
            DatePickerKt.DatePicker(datePickerState, null, null, null, null, null, false, null, composer, 0, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
