package com.moneyfarm.core.strings;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SmithersContext.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\t\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"SmithersContext", "", "smithersContext", "Lcom/moneyfarm/core/strings/SmithersContext;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/moneyfarm/core/strings/SmithersContext;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SmithersContextPreview", "(Landroidx/compose/runtime/Composer;I)V", "LocalSmithers", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalSmithers", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SmithersContextKt {
    private static final ProvidableCompositionLocal<SmithersContext> LocalSmithers = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.moneyfarm.core.strings.SmithersContextKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SmithersContext LocalSmithers$lambda$2;
            LocalSmithers$lambda$2 = SmithersContextKt.LocalSmithers$lambda$2();
            return LocalSmithers$lambda$2;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmithersContext$lambda$0(SmithersContext smithersContext, Function2 function2, int i, int i2, Composer composer, int i3) {
        SmithersContext(smithersContext, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmithersContextPreview$lambda$1(int i, Composer composer, int i2) {
        SmithersContextPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        if ((r9 & 1) != 0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SmithersContext(final SmithersContext smithersContext, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(83443433);
        ComposerKt.sourceInformation(startRestartGroup, "C(SmithersContext)N(smithersContext,content)47@1637L105:SmithersContext.kt#n0ovyg");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                if ((i & 8) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "40@1465L7");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localInspectionMode);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (!((Boolean) consume).booleanValue()) {
                        startRestartGroup.startReplaceGroup(-922567212);
                        startRestartGroup.endReplaceGroup();
                        smithersContext = new SmithersContextImpl();
                    } else {
                        startRestartGroup.startReplaceGroup(-922645425);
                        ComposerKt.sourceInformation(startRestartGroup, "41@1524L7");
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume2 = startRestartGroup.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        PreviewSmithersContextImpl previewSmithersContextImpl = new PreviewSmithersContextImpl(((Context) consume2).getResources());
                        startRestartGroup.endReplaceGroup();
                        smithersContext = previewSmithersContextImpl;
                    }
                    i3 &= -15;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(83443433, i3, -1, "com.moneyfarm.core.strings.SmithersContext (SmithersContext.kt:46)");
                }
                CompositionLocalKt.CompositionLocalProvider(LocalSmithers.provides(smithersContext), content, startRestartGroup, (i3 & b.p) | ProvidedValue.$stable);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.core.strings.SmithersContextKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SmithersContext$lambda$0;
                    SmithersContext$lambda$0 = SmithersContextKt.SmithersContext$lambda$0(SmithersContext.this, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return SmithersContext$lambda$0;
                }
            });
        }
    }

    private static final void SmithersContextPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-873772922);
        ComposerKt.sourceInformation(startRestartGroup, "C(SmithersContextPreview)55@1806L192:SmithersContext.kt#n0ovyg");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-873772922, i, -1, "com.moneyfarm.core.strings.SmithersContextPreview (SmithersContext.kt:55)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$SmithersContextKt.INSTANCE.m10996getLambda$493117558$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.core.strings.SmithersContextKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SmithersContextPreview$lambda$1;
                    SmithersContextPreview$lambda$1 = SmithersContextKt.SmithersContextPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SmithersContextPreview$lambda$1;
                }
            });
        }
    }

    public static final ProvidableCompositionLocal<SmithersContext> getLocalSmithers() {
        return LocalSmithers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmithersContext LocalSmithers$lambda$2() {
        throw new IllegalStateException("You must add your composable function inside SmithersContext {}");
    }
}
