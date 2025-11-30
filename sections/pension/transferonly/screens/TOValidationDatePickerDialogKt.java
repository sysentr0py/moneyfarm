package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.material3.MFDatePickerModalKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: TOValidationDatePickerDialog.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"TOValidationDatePickerDialog", "", "transferOnlyStateHolder", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;", "onDismiss", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TOValidationDatePickerDialog_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOValidationDatePickerDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValidationDatePickerDialog$lambda$5(TransferOnlyStateHolder transferOnlyStateHolder, Function0 function0, int i, int i2, Composer composer, int i3) {
        TOValidationDatePickerDialog(transferOnlyStateHolder, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValidationDatePickerDialog_Preview$lambda$6(int i, Composer composer, int i2) {
        TOValidationDatePickerDialog_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if ((r24 & 1) != 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x009e, code lost:
    
        if (r6 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L40;
     */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.time.ZonedDateTime] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TOValidationDatePickerDialog(TransferOnlyStateHolder transferOnlyStateHolder, final Function0<Unit> onDismiss, Composer composer, final int i, final int i2) {
        TransferOnlyStateHolder transferOnlyStateHolder2;
        int i3;
        final TransferOnlyStateHolder transferOnlyStateHolder3;
        Object obj;
        int i4;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(-24384571);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOValidationDatePickerDialog)N(transferOnlyStateHolder,onDismiss)16@710L7,22@1062L171,28@1255L42,17@722L581:TOValidationDatePickerDialog.kt#mooe5n");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                transferOnlyStateHolder2 = transferOnlyStateHolder;
                if (startRestartGroup.changedInstance(transferOnlyStateHolder2)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            } else {
                transferOnlyStateHolder2 = transferOnlyStateHolder;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            transferOnlyStateHolder2 = transferOnlyStateHolder;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "15@644L12");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    startRestartGroup.startReplaceableGroup(-1168520582);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(855682618);
                    boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (!changed) {
                        obj = rememberedValue;
                    }
                    Object obj2 = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(TransferOnlyStateHolder.class), null, null, 4, null);
                    startRestartGroup.updateRememberedValue(obj2);
                    obj = obj2;
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    transferOnlyStateHolder2 = (TransferOnlyStateHolder) obj;
                    i3 &= -15;
                }
                transferOnlyStateHolder3 = transferOnlyStateHolder2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-24384571, i3, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOValidationDatePickerDialog (TOValidationDatePickerDialog.kt:15)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SmithersContext smithersContext = (SmithersContext) consume;
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]);
                Long valueOf = Long.valueOf(LocalDateTime.of(2024, 1, 1, 0, 0, 0).atZone(ZoneId.of("UTC")).toInstant().toEpochMilli());
                Long valueOf2 = Long.valueOf(System.currentTimeMillis());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1958719632, "CC(remember):TOValidationDatePickerDialog.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(transferOnlyStateHolder3);
                int i5 = i3 & b.p;
                boolean z = changedInstance | (i5 == 32);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValidationDatePickerDialogKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            Unit TOValidationDatePickerDialog$lambda$2$lambda$1;
                            TOValidationDatePickerDialog$lambda$2$lambda$1 = TOValidationDatePickerDialogKt.TOValidationDatePickerDialog$lambda$2$lambda$1(Function0.this, transferOnlyStateHolder3, (Long) obj3);
                            return TOValidationDatePickerDialog$lambda$2$lambda$1;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                Function1 function1 = (Function1) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1958713585, "CC(remember):TOValidationDatePickerDialog.kt#9igjgp");
                boolean z2 = i5 == 32;
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (z2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValidationDatePickerDialogKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TOValidationDatePickerDialog$lambda$4$lambda$3;
                            TOValidationDatePickerDialog$lambda$4$lambda$3 = TOValidationDatePickerDialogKt.TOValidationDatePickerDialog$lambda$4$lambda$3(Function0.this);
                            return TOValidationDatePickerDialog$lambda$4$lambda$3;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                MFDatePickerModalKt.MFDatePickerModal(mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, valueOf, valueOf2, function1, (Function0) rememberedValue3, startRestartGroup, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            transferOnlyStateHolder3 = transferOnlyStateHolder2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValidationDatePickerDialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit TOValidationDatePickerDialog$lambda$5;
                    TOValidationDatePickerDialog$lambda$5 = TOValidationDatePickerDialogKt.TOValidationDatePickerDialog$lambda$5(TransferOnlyStateHolder.this, onDismiss, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    return TOValidationDatePickerDialog$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValidationDatePickerDialog$lambda$2$lambda$1(Function0 function0, TransferOnlyStateHolder transferOnlyStateHolder, Long l) {
        if (l != null) {
            l.longValue();
            transferOnlyStateHolder.updateFilter(l.longValue());
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValidationDatePickerDialog$lambda$4$lambda$3(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TOValidationDatePickerDialog_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-962239122);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOValidationDatePickerDialog_Preview)38@1427L124:TOValidationDatePickerDialog.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-962239122, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOValidationDatePickerDialog_Preview (TOValidationDatePickerDialog.kt:37)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOValidationDatePickerDialogKt.INSTANCE.m20171getLambda$1970499247$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValidationDatePickerDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOValidationDatePickerDialog_Preview$lambda$6;
                    TOValidationDatePickerDialog_Preview$lambda$6 = TOValidationDatePickerDialogKt.TOValidationDatePickerDialog_Preview$lambda$6(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TOValidationDatePickerDialog_Preview$lambda$6;
                }
            });
        }
    }
}
