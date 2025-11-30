package com.moneyfarm.sections.certificates.foreignForm;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.fragment.FragmentKt;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.certificates.AbsGsProductFragment;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: GsW8BenFragment.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/certificates/foreignForm/GsW8BenFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "args", "Lcom/moneyfarm/sections/certificates/foreignForm/GsW8BenFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/certificates/foreignForm/GsW8BenFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "navigateToDetailPage", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GsW8BenFragment extends AbsGsProductFragment {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;
    private final boolean showContactUsIcon;

    public GsW8BenFragment() {
        final GsW8BenFragment gsW8BenFragment = this;
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(GsW8BenFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragment$special$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final GsW8BenFragmentArgs getArgs() {
        return (GsW8BenFragmentArgs) this.args.getValue();
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment
    public boolean getShowContactUsIcon() {
        return this.showContactUsIcon;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        Toolbar navigationFlowToolbar = getNavigationFlowToolbar();
        if (navigationFlowToolbar != null) {
            navigationFlowToolbar.setVisibility(8);
        }
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(346707257, true, new Function2() { // from class: com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$7$lambda$6;
                onCreateView$lambda$7$lambda$6 = GsW8BenFragment.onCreateView$lambda$7$lambda$6(GsW8BenFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$7$lambda$6;
            }
        }));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6(final GsW8BenFragment gsW8BenFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C28@1286L405,28@1271L420:GsW8BenFragment.kt#5ws6u7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(346707257, i, -1, "com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragment.onCreateView.<anonymous>.<anonymous> (GsW8BenFragment.kt:28)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-630432331, true, new Function2() { // from class: com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$7$lambda$6$lambda$5;
                    onCreateView$lambda$7$lambda$6$lambda$5 = GsW8BenFragment.onCreateView$lambda$7$lambda$6$lambda$5(GsW8BenFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5(final GsW8BenFragment gsW8BenFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C29@1320L357,29@1304L373:GsW8BenFragment.kt#5ws6u7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-630432331, i, -1, "com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (GsW8BenFragment.kt:29)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1428165781, true, new Function2() { // from class: com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4;
                    onCreateView$lambda$7$lambda$6$lambda$5$lambda$4 = GsW8BenFragment.onCreateView$lambda$7$lambda$6$lambda$5$lambda$4(GsW8BenFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$7$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4(final GsW8BenFragment gsW8BenFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C32@1441L72,35@1549L88,30@1342L317:GsW8BenFragment.kt#5ws6u7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1428165781, i, -1, "com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GsW8BenFragment.kt:30)");
            }
            ForeignTaxFormActivity.ForeignTaxSource source = gsW8BenFragment.getArgs().getSource();
            Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
            ComposerKt.sourceInformationMarkerStart(composer, -1922215235, "CC(remember):GsW8BenFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(gsW8BenFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0;
                        onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0 = GsW8BenFragment.onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(GsW8BenFragment.this);
                        return onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1922211763, "CC(remember):GsW8BenFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(gsW8BenFragment);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                        onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2 = GsW8BenFragment.onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(GsW8BenFragment.this, ((Boolean) obj).booleanValue());
                        return onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ForeignTaxScreenKt.ForeignTaxScreen(source, function0, (Function1) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(GsW8BenFragment gsW8BenFragment) {
        gsW8BenFragment.finishActivity();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(GsW8BenFragment gsW8BenFragment, boolean z) {
        gsW8BenFragment.navigateToDetailPage();
        return Unit.INSTANCE;
    }

    private final void navigateToDetailPage() {
        Toolbar navigationFlowToolbar = getNavigationFlowToolbar();
        if (navigationFlowToolbar != null) {
            navigationFlowToolbar.setVisibility(0);
        }
        FragmentKt.findNavController(this).popBackStack();
    }
}
