package com.moneyfarm.ds.composables;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.ds.PrivateModeDelegate;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivateMode.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\u001a\u001f\u0010\u0004\u001a\u00020\u0005*\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0015\u0010\u0000\u001a\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002"}, d2 = {"DEFAULT_BLUR_RADIUS", "Landroidx/compose/ui/unit/Dp;", "getDEFAULT_BLUR_RADIUS", "()F", "privateMode", "Landroidx/compose/ui/Modifier;", "customBlurRadius", "privateMode-hXAe_Q4", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/unit/Dp;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "designSystem_playStoreRelease", Constants.ENABLE_DISABLE, ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PrivateModeKt {
    /* renamed from: privateMode-hXAe_Q4, reason: not valid java name */
    public static final Modifier m12114privateModehXAe_Q4(Modifier privateMode, Dp dp, Composer composer, int i, int i2) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(privateMode, "$this$privateMode");
        ComposerKt.sourceInformationMarkerStart(composer, -917282938, "C(privateMode)N(customBlurRadius:c#ui.unit.Dp)17@688L7:PrivateMode.kt#o4hur0");
        if ((i2 & 1) != 0) {
            dp = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-917282938, i, -1, "com.moneyfarm.ds.composables.privateMode (PrivateMode.kt:17)");
        }
        ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localInspectionMode);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (((Boolean) consume).booleanValue()) {
            composer.startReplaceGroup(2101009968);
            composer.endReplaceGroup();
            composer2 = composer;
        } else {
            composer.startReplaceGroup(2101040689);
            ComposerKt.sourceInformation(composer, "20@748L7,21@786L62,22@913L29");
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Context context = (Context) consume2;
            ComposerKt.sourceInformationMarkerStart(composer, -1040601244, "CC(remember):PrivateMode.kt#9igjgp");
            boolean changed = composer.changed(context);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = PrivateModeDelegate.INSTANCE.fromContext(context);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer2 = composer;
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(((PrivateModeDelegate) rememberedValue).getPrivateModeEnabledFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer2, 0, 7);
            if (privateMode_hXAe_Q4$lambda$1(collectAsStateWithLifecycle) && dp != null) {
                privateMode = BlurContentKt.m11359blurContent3ABfNKs(PaddingKt.m1221padding3ABfNKs(privateMode, dp.m8862unboximpl()), dp.m8862unboximpl());
            } else if (privateMode_hXAe_Q4$lambda$1(collectAsStateWithLifecycle)) {
                privateMode = BlurContentKt.m11359blurContent3ABfNKs(privateMode, Dp.m8848constructorimpl(11));
            }
            composer2.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        return privateMode;
    }

    private static final float getDEFAULT_BLUR_RADIUS() {
        return Dp.m8848constructorimpl(11);
    }

    private static final boolean privateMode_hXAe_Q4$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
