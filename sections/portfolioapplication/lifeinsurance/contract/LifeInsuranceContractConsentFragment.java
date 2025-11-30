package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.flexbox.FlexboxLayout;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl;
import com.moneyfarm.databinding.ScreenLifeInsuranceContractConsentBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.html.HtmlActivity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment;
import com.moneyfarm.ui.AttachmentsList;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: LifeInsuranceContractConsentFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J \u0010#\u001a\u00020!2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0013j\u0002`\u0014H\u0002J\u0010\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'H\u0002R\u001b\u0010\u0005\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u000b0\u000b0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel;", "<init>", "()V", "viewModel", "getViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/ScreenLifeInsuranceContractConsentBinding;", "pendingDownload", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/FileToDownload;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "handleDownload", "download", "setBrokerageMandateVisibility", "visible", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceContractConsentFragment extends AbsLifeInsuranceStepFragment<LifeInsuranceContractConsentViewModel> {

    @Deprecated
    public static final String BROKERAGE_MANDATE_CONTRACT_FILE = "brokerageMandates/signatureDocument/pdf";
    private ScreenLifeInsuranceContractConsentBinding binding;
    private Pair<String, String> pendingDownload;
    private final ActivityResultLauncher<String> requestPermissionLauncher;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public LifeInsuranceContractConsentFragment() {
        final LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = LifeInsuranceContractConsentFragment.viewModel_delegate$lambda$0(LifeInsuranceContractConsentFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LifeInsuranceContractConsentViewModel>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LifeInsuranceContractConsentViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function02;
                Function0 function05 = function03;
                Function0 function06 = function0;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsuranceContractConsentViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$$ExternalSyntheticLambda8
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                LifeInsuranceContractConsentFragment.requestPermissionLauncher$lambda$2(LifeInsuranceContractConsentFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = registerForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    public LifeInsuranceContractConsentViewModel getViewModel() {
        return (LifeInsuranceContractConsentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment) {
        return ParametersHolderKt.parametersOf(lifeInsuranceContractConsentFragment.getArguments());
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14151getLifeInsuranceBreadcrumbsContractTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$2(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            Pair<String, String> pair = lifeInsuranceContractConsentFragment.pendingDownload;
            if (pair != null) {
                lifeInsuranceContractConsentFragment.getViewModel().downloadFile(pair.component1(), pair.component2());
            }
        } else {
            FragmentActivity activity = lifeInsuranceContractConsentFragment.getActivity();
            if (activity != null) {
                PermissionUtils.INSTANCE.showRationaleForWriteExternalStorage(activity);
            }
        }
        lifeInsuranceContractConsentFragment.pendingDownload = null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenLifeInsuranceContractConsentBinding inflate = ScreenLifeInsuranceContractConsentBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        NestedScrollView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getViewModel().getShowBrokerageMandate()) {
            ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding = this.binding;
            if (screenLifeInsuranceContractConsentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenLifeInsuranceContractConsentBinding = null;
            }
            screenLifeInsuranceContractConsentBinding.brokerageMandateTitle.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14192x8a8a8f7b(), new MfSParam[0]));
            ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding2 = this.binding;
            if (screenLifeInsuranceContractConsentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenLifeInsuranceContractConsentBinding2 = null;
            }
            WebView webView = screenLifeInsuranceContractConsentBinding2.brokerageMandateWebview;
            HtmlActivity.Companion companion = HtmlActivity.INSTANCE;
            Intrinsics.checkNotNull(webView);
            companion.setupWebView(webView);
            webView.setBackgroundColor(0);
            ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding3 = this.binding;
            if (screenLifeInsuranceContractConsentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenLifeInsuranceContractConsentBinding3 = null;
            }
            NestedScrollView scrollView = screenLifeInsuranceContractConsentBinding3.scrollView;
            Intrinsics.checkNotNullExpressionValue(scrollView, "scrollView");
            isNotAttached.setupWithNestedScroll(webView, scrollView);
            ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding4 = this.binding;
            if (screenLifeInsuranceContractConsentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenLifeInsuranceContractConsentBinding4 = null;
            }
            ButtonSimple buttonSimple = screenLifeInsuranceContractConsentBinding4.downloadBrokerageMandate;
            buttonSimple.setStyle(ButtonSimple.Style.SecondarySmall.INSTANCE);
            ButtonSimple.setText$default(buttonSimple, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14188x1932bfcb(), new MfSParam[0]), false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LifeInsuranceContractConsentFragment.onViewCreated$lambda$5$lambda$4(LifeInsuranceContractConsentFragment.this, view2);
                }
            });
            ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding5 = this.binding;
            if (screenLifeInsuranceContractConsentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenLifeInsuranceContractConsentBinding5 = null;
            }
            final LinkSimple linkSimple = screenLifeInsuranceContractConsentBinding5.brokerageMandateInfo;
            linkSimple.setStyle(LinkStyle.Small);
            linkSimple.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14190x6c81d665(), new MfSParam[0]));
            linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LifeInsuranceContractConsentFragment.onViewCreated$lambda$10$lambda$9(LinkSimple.this, this, view2);
                }
            });
            setBrokerageMandateVisibility(true);
        } else {
            setBrokerageMandateVisibility(false);
        }
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding6 = this.binding;
        if (screenLifeInsuranceContractConsentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding6 = null;
        }
        screenLifeInsuranceContractConsentBinding6.termsAndConditionsTitle.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14195x3f96e47d(), new MfSParam[0]));
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding7 = this.binding;
        if (screenLifeInsuranceContractConsentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding7 = null;
        }
        screenLifeInsuranceContractConsentBinding7.termsAndConditionsText.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14194x1e036474(), new MfSParam[0]));
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding8 = this.binding;
        if (screenLifeInsuranceContractConsentBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding8 = null;
        }
        screenLifeInsuranceContractConsentBinding8.termsAndConditionsAttachments.setItems(Companion.getAttachments(), new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$11;
                onViewCreated$lambda$11 = LifeInsuranceContractConsentFragment.onViewCreated$lambda$11(LifeInsuranceContractConsentFragment.this, (String) obj, (String) obj2);
                return onViewCreated$lambda$11;
            }
        });
        AbsLifeInsuranceStepFragment.Companion companion2 = AbsLifeInsuranceStepFragment.Companion;
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding9 = this.binding;
        if (screenLifeInsuranceContractConsentBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding9 = null;
        }
        CellFormItemSelectionDetailed termsAndConditionsCheckbox = screenLifeInsuranceContractConsentBinding9.termsAndConditionsCheckbox;
        Intrinsics.checkNotNullExpressionValue(termsAndConditionsCheckbox, "termsAndConditionsCheckbox");
        companion2.setupCheckbox(termsAndConditionsCheckbox, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14193x65b4746a(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceContractConsentFragment.onViewCreated$lambda$12(LifeInsuranceContractConsentFragment.this, view2);
            }
        });
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding10 = this.binding;
        if (screenLifeInsuranceContractConsentBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding10 = null;
        }
        screenLifeInsuranceContractConsentBinding10.biometricsTitle.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14187x27dd3dd4(), new MfSParam[0]));
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding11 = this.binding;
        if (screenLifeInsuranceContractConsentBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding11 = null;
        }
        screenLifeInsuranceContractConsentBinding11.biometricsText.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14186xe371043d(), new MfSParam[0]));
        AbsLifeInsuranceStepFragment.Companion companion3 = AbsLifeInsuranceStepFragment.Companion;
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding12 = this.binding;
        if (screenLifeInsuranceContractConsentBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding12 = null;
        }
        CellFormItemSelectionDetailed biometricsCheckbox = screenLifeInsuranceContractConsentBinding12.biometricsCheckbox;
        Intrinsics.checkNotNullExpressionValue(biometricsCheckbox, "biometricsCheckbox");
        companion3.setupCheckbox(biometricsCheckbox, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14185x784b07b3(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceContractConsentFragment.onViewCreated$lambda$13(LifeInsuranceContractConsentFragment.this, view2);
            }
        });
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding13 = this.binding;
        if (screenLifeInsuranceContractConsentBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding13 = null;
        }
        NotificationView notificationView = screenLifeInsuranceContractConsentBinding13.notification;
        NotificationView.setStyle$default(notificationView, NotificationType.Error.INSTANCE, false, false, 6, null);
        notificationView.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13921getGenericPlaceholderApiFailureSaveAlertErrorMessageJxLJQgU(), new MfSParam[0]));
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding14 = this.binding;
        if (screenLifeInsuranceContractConsentBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding14 = null;
        }
        ButtonSimple buttonSimple2 = screenLifeInsuranceContractConsentBinding14.cta;
        buttonSimple2.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceContractConsentFragment.onViewCreated$lambda$17$lambda$16(LifeInsuranceContractConsentFragment.this, view2);
            }
        });
        ButtonSimple.setText$default(buttonSimple2, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]), false, 2, null);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new LifeInsuranceContractConsentFragment$onViewCreated$9(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new LifeInsuranceContractConsentFragment$onViewCreated$10(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new LifeInsuranceContractConsentFragment$onViewCreated$11(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner4), null, null, new LifeInsuranceContractConsentFragment$onViewCreated$12(this, view, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5$lambda$4(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, View view) {
        lifeInsuranceContractConsentFragment.handleDownload(TuplesKt.to(BROKERAGE_MANDATE_CONTRACT_FILE, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14189xe72e5f30(), new MfSParam[0]) + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$10$lambda$9(LinkSimple linkSimple, LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, View view) {
        Context context = linkSimple.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = new BottomSheetContent(context).setHeader(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14190x6c81d665(), new MfSParam[0])).setText(CommonUtils.INSTANCE.fromHtmlCompat(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14191x74b31703(), new MfSParam[0])));
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
        FragmentManager childFragmentManager = lifeInsuranceContractConsentFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(childFragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$11(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, String url, String fileName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        lifeInsuranceContractConsentFragment.handleDownload(TuplesKt.to(url, fileName));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$12(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, View view) {
        lifeInsuranceContractConsentFragment.getViewModel().toggleTermsAndConditionsAgreementConsent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$13(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, View view) {
        lifeInsuranceContractConsentFragment.getViewModel().toggleBiometricDataUsageAgreementConsent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$17$lambda$16(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, View view) {
        String id;
        LifeInsuranceEntity currentLifeInsuranceEntity = lifeInsuranceContractConsentFragment.getParentViewModel().getCurrentLifeInsuranceEntity();
        if (currentLifeInsuranceEntity == null || (id = currentLifeInsuranceEntity.getId()) == null) {
            return;
        }
        lifeInsuranceContractConsentFragment.getViewModel().updateConsent(id);
    }

    private final void handleDownload(Pair<String, String> download) {
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        if (PermissionUtils.INSTANCE.canWriteExternalStorage(requireActivity)) {
            getViewModel().downloadFile(download.getFirst(), download.getSecond());
        } else {
            this.pendingDownload = download;
            PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(requireActivity, this.requestPermissionLauncher);
        }
    }

    private final void setBrokerageMandateVisibility(boolean visible) {
        ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding = this.binding;
        if (screenLifeInsuranceContractConsentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceContractConsentBinding = null;
        }
        FlexboxLayout brokerageMandateActionsContainer = screenLifeInsuranceContractConsentBinding.brokerageMandateActionsContainer;
        Intrinsics.checkNotNullExpressionValue(brokerageMandateActionsContainer, "brokerageMandateActionsContainer");
        brokerageMandateActionsContainer.setVisibility(visible ? 0 : 8);
        FrameLayout brokerageMandateWebviewContainer = screenLifeInsuranceContractConsentBinding.brokerageMandateWebviewContainer;
        Intrinsics.checkNotNullExpressionValue(brokerageMandateWebviewContainer, "brokerageMandateWebviewContainer");
        brokerageMandateWebviewContainer.setVisibility(visible ? 0 : 8);
        TextView brokerageMandateTitle = screenLifeInsuranceContractConsentBinding.brokerageMandateTitle;
        Intrinsics.checkNotNullExpressionValue(brokerageMandateTitle, "brokerageMandateTitle");
        brokerageMandateTitle.setVisibility(visible ? 0 : 8);
    }

    /* compiled from: LifeInsuranceContractConsentFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentFragment$Companion;", "", "<init>", "()V", "BROKERAGE_MANDATE_CONTRACT_FILE", "", "attachments", "", "Lcom/moneyfarm/ui/AttachmentsList$Item;", "getAttachments", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<AttachmentsList.Item> getAttachments() {
            return CollectionsKt.listOf((Object[]) new AttachmentsList.Item[]{new AttachmentsList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14176xc90e7920(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14175xc1847d3e(), new MfSParam[0]), AttachmentsList.Item.Type.DownloadPdf), new AttachmentsList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14178xaaec42bf(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14177xb00783bf(), new MfSParam[0]), AttachmentsList.Item.Type.DownloadPdf), new AttachmentsList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14180x8cca0c5e(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14179x9e8a8a40(), new MfSParam[0]), AttachmentsList.Item.Type.DownloadPdf), new AttachmentsList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14184x50859f9c(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14183x7b909742(), new MfSParam[0]), AttachmentsList.Item.Type.BrowserLink)});
        }
    }
}
