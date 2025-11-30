package com.moneyfarm.sections.account.billing;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.ScreenBillingBinding;
import com.moneyfarm.domain.entities.payment.InvoiceEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.billing.BillingActivity;
import com.moneyfarm.sections.account.billing.BillingViewModel;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ResponseBody;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: BillingActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "BillingFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BillingActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: BillingActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) BillingActivity.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, BillingFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: BillingActivity.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0006\u0010'\u001a\u00020%J\u0016\u0010(\u001a\u00020%2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J\u000e\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020\u0010J\u000e\u0010,\u001a\u00020%2\u0006\u0010.\u001a\u00020\u0012J\u001c\u0010,\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00070\u00070\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019¨\u00060²\u0006\n\u00101\u001a\u000202X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingActivity$BillingFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mFilterAll", "", "mFilter", "binding", "Lcom/moneyfarm/databinding/ScreenBillingBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenBillingBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenBillingBinding;)V", "pendingRequestForInvoice", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;", "pendingRequestForDiscrepancy", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity$Discrepancy;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "billingViewModel", "Lcom/moneyfarm/sections/account/billing/BillingViewModel;", "getBillingViewModel", "()Lcom/moneyfarm/sections/account/billing/BillingViewModel;", "billingViewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupCompose", "setupFilter", "years", "", "", "getFile", "invoice", "discrepancy", "Companion", "app_playStoreRelease", "viewState", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class BillingFragment extends MfAbsFragment {

        /* renamed from: billingViewModel$delegate, reason: from kotlin metadata */
        private final Lazy billingViewModel;
        public ScreenBillingBinding binding;
        private String mFilter;
        private String mFilterAll;
        private InvoiceEntity.Discrepancy pendingRequestForDiscrepancy;
        private InvoiceEntity pendingRequestForInvoice;
        private final ActivityResultLauncher<String> requestPermissionLauncher;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public BillingFragment() {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12726getAccountBillingFilterAllJxLJQgU(), new MfSParam[0]);
            this.mFilterAll = m12700smithersCeaDx_A;
            this.mFilter = m12700smithersCeaDx_A;
            ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda11
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    BillingActivity.BillingFragment.requestPermissionLauncher$lambda$0(BillingActivity.BillingFragment.this, (Boolean) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
            this.requestPermissionLauncher = registerForActivityResult;
            final BillingFragment billingFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.billingViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<BillingViewModel>() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.account.billing.BillingViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final BillingViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function0;
                    Function0 function05 = function02;
                    Function0 function06 = function03;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(BillingViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        /* compiled from: BillingActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingActivity$BillingFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/billing/BillingActivity$BillingFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final BillingFragment newInstance() {
                Bundle bundle = new Bundle();
                BillingFragment billingFragment = new BillingFragment();
                billingFragment.setArguments(bundle);
                return billingFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.AccountBilling;
        }

        public final ScreenBillingBinding getBinding() {
            ScreenBillingBinding screenBillingBinding = this.binding;
            if (screenBillingBinding != null) {
                return screenBillingBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            return null;
        }

        public final void setBinding(ScreenBillingBinding screenBillingBinding) {
            Intrinsics.checkNotNullParameter(screenBillingBinding, "<set-?>");
            this.binding = screenBillingBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void requestPermissionLauncher$lambda$0(BillingFragment billingFragment, Boolean isGranted) {
            Intrinsics.checkNotNullParameter(isGranted, "isGranted");
            if (isGranted.booleanValue()) {
                billingFragment.getFile(billingFragment.pendingRequestForInvoice, billingFragment.pendingRequestForDiscrepancy);
                return;
            }
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context requireContext = billingFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            companion.showRationaleForWriteExternalStorage(requireContext);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final BillingViewModel getBillingViewModel() {
            return (BillingViewModel) this.billingViewModel.getValue();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenBillingBinding inflate = ScreenBillingBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            setBinding(inflate);
            LinearLayout root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12723getAccountBillingJxLJQgU(), new MfSParam[0]), false, 2, null);
            return onInflateView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getBillingViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new BillingActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$1;
                    onViewCreated$lambda$1 = BillingActivity.BillingFragment.onViewCreated$lambda$1(BillingActivity.BillingFragment.this, (AppRoute.RouteTo) obj);
                    return onViewCreated$lambda$1;
                }
            }));
            setupCompose();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$1(BillingFragment billingFragment, AppRoute.RouteTo routeTo) {
            AppRouter appRouter = billingFragment.getAppRouter();
            Context requireContext = billingFragment.requireContext();
            Intrinsics.checkNotNull(routeTo);
            AppRouter.navigateTo$default(appRouter, requireContext, routeTo, false, 4, null);
            return Unit.INSTANCE;
        }

        public final void setupCompose() {
            getBinding().composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-930277971, true, new Function2() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = BillingActivity.BillingFragment.setupCompose$lambda$18(BillingActivity.BillingFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setupCompose$lambda$18(final BillingFragment billingFragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C126@5145L2286,126@5130L2301:BillingActivity.kt#pbxxb");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-930277971, i, -1, "com.moneyfarm.sections.account.billing.BillingActivity.BillingFragment.setupCompose.<anonymous> (BillingActivity.kt:126)");
                }
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-262090831, true, new Function2() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit unit;
                        unit = BillingActivity.BillingFragment.setupCompose$lambda$18$lambda$17(BillingActivity.BillingFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                        return unit;
                    }
                }, composer, 54), composer, 24576, 15);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setupCompose$lambda$18$lambda$17(final BillingFragment billingFragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C127@5183L2230,127@5167L2246:BillingActivity.kt#pbxxb");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-262090831, i, -1, "com.moneyfarm.sections.account.billing.BillingActivity.BillingFragment.setupCompose.<anonymous>.<anonymous> (BillingActivity.kt:127)");
                }
                SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(212290769, true, new Function2() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit unit;
                        unit = BillingActivity.BillingFragment.setupCompose$lambda$18$lambda$17$lambda$16(BillingActivity.BillingFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                        return unit;
                    }
                }, composer, 54), composer, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setupCompose$lambda$18$lambda$17$lambda$16(final BillingFragment billingFragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C128@5230L87,128@5209L108,132@5387L16:BillingActivity.kt#pbxxb");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(212290769, i, -1, "com.moneyfarm.sections.account.billing.BillingActivity.BillingFragment.setupCompose.<anonymous>.<anonymous>.<anonymous> (BillingActivity.kt:128)");
                }
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -2146999608, "CC(remember):BillingActivity.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(billingFragment);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = (Function2) new BillingActivity$BillingFragment$setupCompose$1$1$1$1$1(billingFragment, null);
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 6);
                BillingViewModel.BillingViewState billingViewState = setupCompose$lambda$18$lambda$17$lambda$16$lambda$3(SnapshotStateKt.collectAsState(billingFragment.getBillingViewModel().getViewState(), null, composer, 0, 1));
                if (billingViewState instanceof BillingViewModel.BillingViewState.Loading) {
                    composer.startReplaceGroup(-2132170018);
                    ComposerKt.sourceInformation(composer, "136@5593L156,136@5570L179");
                    Unit unit2 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -2146987923, "CC(remember):BillingActivity.kt#9igjgp");
                    boolean changedInstance2 = composer.changedInstance(billingFragment);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                DisposableEffectResult disposableEffectResult;
                                disposableEffectResult = BillingActivity.BillingFragment.setupCompose$lambda$18$lambda$17$lambda$16$lambda$6$lambda$5(BillingActivity.BillingFragment.this, (DisposableEffectScope) obj);
                                return disposableEffectResult;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue2, composer, 6);
                    composer.endReplaceGroup();
                } else if (billingViewState instanceof BillingViewModel.BillingViewState.Error) {
                    composer.startReplaceGroup(-2131840364);
                    ComposerKt.sourceInformation(composer, "148@6316L35,143@5889L605");
                    String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12999getAlertErrorGenericTitleJxLJQgU(), new MfSParam[0]);
                    String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12723getAccountBillingJxLJQgU(), new MfSParam[0]);
                    String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12993getAlertErrorActionRetryJxLJQgU(), new MfSParam[0]);
                    ComposerKt.sourceInformationMarkerStart(composer, -2146964908, "CC(remember):BillingActivity.kt#9igjgp");
                    boolean changedInstance3 = composer.changedInstance(billingFragment);
                    Object rememberedValue3 = composer.rememberedValue();
                    if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit3;
                                unit3 = BillingActivity.BillingFragment.setupCompose$lambda$18$lambda$17$lambda$16$lambda$8$lambda$7(BillingActivity.BillingFragment.this);
                                return unit3;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, (Function0) rememberedValue3, 1, null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0, composer, EmptyStateData.Error.$stable | 48, 4);
                    composer.endReplaceGroup();
                } else {
                    if (!(billingViewState instanceof BillingViewModel.BillingViewState.BillingState)) {
                        composer.startReplaceGroup(-2146991365);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(-2131091621);
                    ComposerKt.sourceInformation(composer, "155@6663L160,155@6641L182,164@7166L135,162@6976L31,163@7066L39,160@6857L478");
                    ComposerKt.sourceInformationMarkerStart(composer, -2146953679, "CC(remember):BillingActivity.kt#9igjgp");
                    boolean changedInstance4 = composer.changedInstance(billingFragment) | composer.changed(billingViewState);
                    Object rememberedValue4 = composer.rememberedValue();
                    if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = (Function2) new BillingActivity$BillingFragment$setupCompose$1$1$1$4$1(billingFragment, billingViewState, null);
                        composer.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    EffectsKt.LaunchedEffect(billingViewState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer, 0);
                    BillingViewModel.BillingViewState.BillingState billingState = (BillingViewModel.BillingViewState.BillingState) billingViewState;
                    ComposerKt.sourceInformationMarkerStart(composer, -2146937608, "CC(remember):BillingActivity.kt#9igjgp");
                    boolean changedInstance5 = composer.changedInstance(billingFragment);
                    Object rememberedValue5 = composer.rememberedValue();
                    if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit3;
                                unit3 = BillingActivity.BillingFragment.setupCompose$lambda$18$lambda$17$lambda$16$lambda$11$lambda$10(BillingActivity.BillingFragment.this);
                                return unit3;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue5);
                    }
                    Function0 function0 = (Function0) rememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -2146943792, "CC(remember):BillingActivity.kt#9igjgp");
                    boolean changedInstance6 = composer.changedInstance(billingFragment);
                    Object rememberedValue6 = composer.rememberedValue();
                    if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit unit3;
                                unit3 = BillingActivity.BillingFragment.setupCompose$lambda$18$lambda$17$lambda$16$lambda$13$lambda$12(BillingActivity.BillingFragment.this, (InvoiceEntity) obj);
                                return unit3;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue6);
                    }
                    Function1 function1 = (Function1) rememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -2146940904, "CC(remember):BillingActivity.kt#9igjgp");
                    boolean changedInstance7 = composer.changedInstance(billingFragment);
                    Object rememberedValue7 = composer.rememberedValue();
                    if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue7 = new Function1() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit unit3;
                                unit3 = BillingActivity.BillingFragment.setupCompose$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(BillingActivity.BillingFragment.this, (InvoiceEntity.Discrepancy) obj);
                                return unit3;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    BillingActivityKt.access$BillingScreen(billingState, function0, function1, (Function1) rememberedValue7, composer, 0);
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DisposableEffectResult setupCompose$lambda$18$lambda$17$lambda$16$lambda$6$lambda$5(final BillingFragment billingFragment, DisposableEffectScope DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            billingFragment.setLoading(true);
            return new DisposableEffectResult() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$setupCompose$lambda$18$lambda$17$lambda$16$lambda$6$lambda$5$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                    BillingActivity.BillingFragment.this.setLoading(false);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setupCompose$lambda$18$lambda$17$lambda$16$lambda$8$lambda$7(BillingFragment billingFragment) {
            billingFragment.getBillingViewModel().loadInvoices();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setupCompose$lambda$18$lambda$17$lambda$16$lambda$13$lambda$12(BillingFragment billingFragment, InvoiceEntity invoice) {
            Intrinsics.checkNotNullParameter(invoice, "invoice");
            billingFragment.getFile(invoice);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setupCompose$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(BillingFragment billingFragment, InvoiceEntity.Discrepancy discrepancy) {
            Intrinsics.checkNotNullParameter(discrepancy, "discrepancy");
            billingFragment.getFile(discrepancy);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setupCompose$lambda$18$lambda$17$lambda$16$lambda$11$lambda$10(BillingFragment billingFragment) {
            AppRouter.navigateTo$default(billingFragment.getAppRouter(), billingFragment.getContext(), new AppRoute.RouteToInvite(), false, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setupFilter(final List<Integer> years) {
            final Toolbar toolbar;
            Menu menu;
            final MenuItem add;
            if (!CollectionsKt.contains(years, StringsKt.toIntOrNull(this.mFilter))) {
                this.mFilter = this.mFilterAll;
            }
            if (years.size() <= 1 || (toolbar = getToolbar()) == null || (menu = toolbar.getMenu()) == null || (add = menu.add(this.mFilter)) == null) {
                return;
            }
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("calendar-03");
            Context context = toolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            add.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, false, (Integer) null, false, 62, (Object) null));
            add.setShowAsAction(2);
            add.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda10
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean z;
                    z = BillingActivity.BillingFragment.setupFilter$lambda$23$lambda$22$lambda$21(Toolbar.this, this, years, add, menuItem);
                    return z;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setupFilter$lambda$23$lambda$22$lambda$21(Toolbar toolbar, final BillingFragment billingFragment, List list, final MenuItem menuItem, MenuItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            View childAt = toolbar.getChildAt(toolbar.getChildCount() - 1);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            PopupMenu popupMenu$default = isNotAttached.getPopupMenu$default(childAt, 0, 2, null);
            popupMenu$default.getMenu().add(billingFragment.mFilterAll);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                popupMenu$default.getMenu().add(String.valueOf(((Number) it2.next()).intValue()));
            }
            popupMenu$default.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$$ExternalSyntheticLambda7
                @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem2) {
                    boolean z;
                    z = BillingActivity.BillingFragment.setupFilter$lambda$23$lambda$22$lambda$21$lambda$20(BillingActivity.BillingFragment.this, menuItem, menuItem2);
                    return z;
                }
            });
            popupMenu$default.show();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setupFilter$lambda$23$lambda$22$lambda$21$lambda$20(BillingFragment billingFragment, MenuItem menuItem, MenuItem menuItem2) {
            String valueOf = String.valueOf(menuItem2.getTitle());
            billingFragment.mFilter = valueOf;
            menuItem.setTitle(valueOf);
            BillingViewModel billingViewModel = billingFragment.getBillingViewModel();
            Integer intOrNull = StringsKt.toIntOrNull(billingFragment.mFilter);
            billingViewModel.changeFilter(intOrNull != null ? intOrNull.intValue() : -1);
            return true;
        }

        public final void getFile(InvoiceEntity invoice) {
            Intrinsics.checkNotNullParameter(invoice, "invoice");
            getFile(invoice, null);
        }

        public final void getFile(InvoiceEntity.Discrepancy discrepancy) {
            Intrinsics.checkNotNullParameter(discrepancy, "discrepancy");
            getFile(null, discrepancy);
        }

        private final void getFile(InvoiceEntity invoice, InvoiceEntity.Discrepancy discrepancy) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            CommonUtils.INSTANCE.closeKeyboard(getView());
            FragmentActivity fragmentActivity = activity;
            if (!PermissionUtils.INSTANCE.canWriteExternalStorage(fragmentActivity)) {
                this.pendingRequestForInvoice = invoice;
                this.pendingRequestForDiscrepancy = discrepancy;
                PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(activity, this.requestPermissionLauncher);
                return;
            }
            this.pendingRequestForInvoice = null;
            this.pendingRequestForDiscrepancy = null;
            if (invoice != null) {
                File publicDownloadsDirFile = CommonUtils.INSTANCE.getPublicDownloadsDirFile(fragmentActivity, invoice.getFilename());
                Uri fileProviderUri = isNotAttached.getFileProviderUri(fragmentActivity, publicDownloadsDirFile);
                setLoading(true);
                getBillingViewModel().getInvoiceFile(activity, String.valueOf(invoice.getId()), getFile$getCallback(this, activity, publicDownloadsDirFile, fileProviderUri));
                return;
            }
            if (discrepancy != null) {
                File publicDownloadsDirFile2 = CommonUtils.INSTANCE.getPublicDownloadsDirFile(fragmentActivity, discrepancy.getFilename());
                Uri fileProviderUri2 = isNotAttached.getFileProviderUri(fragmentActivity, publicDownloadsDirFile2);
                setLoading(true);
                getBillingViewModel().getChargedDiscrepancyFile(activity, String.valueOf(discrepancy.getId()), getFile$getCallback(this, activity, publicDownloadsDirFile2, fileProviderUri2));
            }
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$getFile$getCallback$1] */
        private static final BillingActivity$BillingFragment$getFile$getCallback$1 getFile$getCallback(final BillingFragment billingFragment, final FragmentActivity fragmentActivity, final File file, final Uri uri) {
            return new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$getFile$getCallback$1
                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onResponse(ResponseBody response) {
                    BillingActivity.BillingFragment.this.setLoading(false);
                    if (response == null) {
                        return;
                    }
                    CommonUtils.INSTANCE.writeFile(file, response.byteStream());
                    if (file.exists()) {
                        CommonUtils.INSTANCE.startActivityPDF(fragmentActivity, uri);
                    }
                }

                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onFailure(MfError error) {
                    BillingActivity.BillingFragment.this.setLoading(false);
                }
            };
        }

        private static final BillingViewModel.BillingViewState setupCompose$lambda$18$lambda$17$lambda$16$lambda$3(State<? extends BillingViewModel.BillingViewState> state) {
            return state.getValue();
        }
    }
}
