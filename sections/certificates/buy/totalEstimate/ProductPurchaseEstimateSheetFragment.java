package com.moneyfarm.sections.certificates.buy.totalEstimate;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavArgsLazy;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;

/* compiled from: ProductPurchaseEstimateSheetFragment.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/totalEstimate/ProductPurchaseEstimateSheetFragment;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "args", "Lcom/moneyfarm/sections/certificates/buy/totalEstimate/ProductPurchaseEstimateSheetFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/certificates/buy/totalEstimate/ProductPurchaseEstimateSheetFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductPurchaseEstimateSheetFragment extends MfBottomSheetFragment {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;

    public ProductPurchaseEstimateSheetFragment() {
        final ProductPurchaseEstimateSheetFragment productPurchaseEstimateSheetFragment = this;
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(ProductPurchaseEstimateSheetFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.certificates.buy.totalEstimate.ProductPurchaseEstimateSheetFragment$special$$inlined$navArgs$1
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
    private final ProductPurchaseEstimateSheetFragmentArgs getArgs() {
        return (ProductPurchaseEstimateSheetFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(1362565560, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.totalEstimate.ProductPurchaseEstimateSheetFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$2;
                onViewCreated$lambda$2 = ProductPurchaseEstimateSheetFragment.onViewCreated$lambda$2(ProductPurchaseEstimateSheetFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$2;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(ProductPurchaseEstimateSheetFragment productPurchaseEstimateSheetFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1788L9,39@1746L52:ProductPurchaseEstimateSheetFragment.kt#7djhmb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1362565560, i, -1, "com.moneyfarm.sections.certificates.buy.totalEstimate.ProductPurchaseEstimateSheetFragment.onViewCreated.<anonymous> (ProductPurchaseEstimateSheetFragment.kt:39)");
            }
            ProductPurchaseEstimateSheetFragmentArgs args = productPurchaseEstimateSheetFragment.getArgs();
            ComposerKt.sourceInformationMarkerStart(composer, -539520319, "CC(remember):ProductPurchaseEstimateSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(productPurchaseEstimateSheetFragment);
            ProductPurchaseEstimateSheetFragment$onViewCreated$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new ProductPurchaseEstimateSheetFragment$onViewCreated$1$1$1(productPurchaseEstimateSheetFragment);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ProductPurchaseEstimateSheetFragmentKt.InfoSheetContent(args, (Function0) ((KFunction) rememberedValue), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
