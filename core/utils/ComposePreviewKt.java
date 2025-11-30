package com.moneyfarm.core.utils;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComposePreview.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"ComposePreview", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposePreviewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposePreview$lambda$3(Function2 function2, int i, Composer composer, int i2) {
        ComposePreview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ComposePreview(final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1463902194);
        ComposerKt.sourceInformation(startRestartGroup, "C(ComposePreview)N(content)11@390L229,11@375L244:ComposePreview.kt#k0v95l");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(content) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1463902194, i2, -1, "com.moneyfarm.core.utils.ComposePreview (ComposePreview.kt:10)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1573276910, true, new Function2() { // from class: com.moneyfarm.core.utils.ComposePreviewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ComposePreview$lambda$2;
                    ComposePreview$lambda$2 = ComposePreviewKt.ComposePreview$lambda$2(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ComposePreview$lambda$2;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.core.utils.ComposePreviewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ComposePreview$lambda$3;
                    ComposePreview$lambda$3 = ComposePreviewKt.ComposePreview$lambda$3(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ComposePreview$lambda$3;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposePreview$lambda$2(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C12@416L197,12@400L213:ComposePreview.kt#k0v95l");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1573276910, i, -1, "com.moneyfarm.core.utils.ComposePreview.<anonymous> (ComposePreview.kt:12)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(2103719986, true, new Function2() { // from class: com.moneyfarm.core.utils.ComposePreviewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ComposePreview$lambda$2$lambda$1;
                    ComposePreview$lambda$2$lambda$1 = ComposePreviewKt.ComposePreview$lambda$2$lambda$1(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ComposePreview$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposePreview$lambda$2$lambda$1(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@519L6,16@562L41,13@430L173:ComposePreview.kt#k0v95l");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2103719986, i, -1, "com.moneyfarm.core.utils.ComposePreview.<anonymous>.<anonymous> (ComposePreview.kt:13)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getPrimary().m12618getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-273007498, true, new Function2() { // from class: com.moneyfarm.core.utils.ComposePreviewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ComposePreview$lambda$2$lambda$1$lambda$0;
                    ComposePreview$lambda$2$lambda$1$lambda$0 = ComposePreviewKt.ComposePreview$lambda$2$lambda$1$lambda$0(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ComposePreview$lambda$2$lambda$1$lambda$0;
                }
            }, composer, 54), composer, 1572870, 58);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposePreview$lambda$2$lambda$1$lambda$0(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C17@580L9:ComposePreview.kt#k0v95l");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-273007498, i, -1, "com.moneyfarm.core.utils.ComposePreview.<anonymous>.<anonymous>.<anonymous> (ComposePreview.kt:17)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
