package com.moneyfarm.sections.paymentorder;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import com.moneyfarm.data.publicApi.payment.PaymentOrderStatus;
import com.moneyfarm.databinding.ScreenActionPanelPaymentOrderDetailBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity;
import com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.SelectionDetailedViewContent;
import com.moneyfarm.ui.TimelineContent;
import com.moneyfarm.ui.common.ContentCard;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PaymentOrderDetailActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "ActionPanelPaymentOrderDetailFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PaymentOrderDetailActivity extends MfAbsPinActivity {
    public static final String PARAM_ID = "PARAM_ID";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PaymentOrderDetailActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailActivity$Companion;", "", "<init>", "()V", "PARAM_ID", "", "launch", "", "context", "Landroid/content/Context;", "paymentOrderId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String paymentOrderId) {
            Intrinsics.checkNotNullParameter(paymentOrderId, "paymentOrderId");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) PaymentOrderDetailActivity.class).putExtra("PARAM_ID", paymentOrderId));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        ActionPanelPaymentOrderDetailFragment.Companion companion = ActionPanelPaymentOrderDetailFragment.INSTANCE;
        String stringExtra = getIntent().getStringExtra("PARAM_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        beginTransaction.replace(i, companion.newInstance(stringExtra)).commitAllowingStateLoss();
    }

    /* compiled from: PaymentOrderDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010(\u001a\u00020\u0015H\u0016J$\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002J\u0016\u00100\u001a\u00020\u00152\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u001e\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u00182\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019H\u0002J\u0010\u00105\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u001dH\u0002R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0016\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00190\u00170\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mPaymentOrderDetailViewModel", "Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel;", "getMPaymentOrderDetailViewModel", "()Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel;", "mPaymentOrderDetailViewModel$delegate", "Lkotlin/Lazy;", "mBinding", "Lcom/moneyfarm/databinding/ScreenActionPanelPaymentOrderDetailBinding;", "mAlert", "Landroidx/appcompat/app/AlertDialog;", "mLoadingObserver", "Landroidx/lifecycle/Observer;", "", "mErrorRetryObserver", "Lkotlin/Function0;", "", "mPaymentOrderDetailObserver", "Lkotlin/Triple;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "", "Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel$SummaryEntry;", "Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel$TimelineEntry;", "mCancelPaymentOrderObserver", "Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel$CancelPaymentOrderData;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "onResume", "getEntry", "Lcom/moneyfarm/ui/SelectionDetailedViewContent;", "context", "Landroid/content/Context;", "title", "", "text", "setupSummary", "summary", "setupTimeline", "paymentOrder", "timeline", "cancelPaymentOrder", "data", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ActionPanelPaymentOrderDetailFragment extends MfAbsFragment {
        private AlertDialog mAlert;
        private ScreenActionPanelPaymentOrderDetailBinding mBinding;
        private final Observer<PaymentOrderDetailViewModel.CancelPaymentOrderData> mCancelPaymentOrderObserver;
        private final Observer<Function0<Unit>> mErrorRetryObserver;
        private final Observer<Boolean> mLoadingObserver;
        private final Observer<Triple<PaymentOrder, List<PaymentOrderDetailViewModel.SummaryEntry>, List<PaymentOrderDetailViewModel.TimelineEntry>>> mPaymentOrderDetailObserver;

        /* renamed from: mPaymentOrderDetailViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mPaymentOrderDetailViewModel;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: PaymentOrderDetailActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PaymentOrderStatus.values().length];
                try {
                    iArr[PaymentOrderStatus.Draft.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PaymentOrderStatus.Confirmed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public ActionPanelPaymentOrderDetailFragment() {
            final ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mPaymentOrderDetailViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PaymentOrderDetailViewModel>() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final PaymentOrderDetailViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PaymentOrderDetailViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.mLoadingObserver = new Observer() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.mLoadingObserver$lambda$0(PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this, ((Boolean) obj).booleanValue());
                }
            };
            this.mErrorRetryObserver = new Observer() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda5
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.mErrorRetryObserver$lambda$5(PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this, (Function0) obj);
                }
            };
            this.mPaymentOrderDetailObserver = new Observer() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.mPaymentOrderDetailObserver$lambda$12(PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this, (Triple) obj);
                }
            };
            this.mCancelPaymentOrderObserver = new Observer() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda7
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.mCancelPaymentOrderObserver$lambda$13(PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this, (PaymentOrderDetailViewModel.CancelPaymentOrderData) obj);
                }
            };
        }

        /* compiled from: PaymentOrderDetailActivity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment;", "paymentOrderId", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ActionPanelPaymentOrderDetailFragment newInstance(String paymentOrderId) {
                Intrinsics.checkNotNullParameter(paymentOrderId, "paymentOrderId");
                ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment = new ActionPanelPaymentOrderDetailFragment();
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_ID", paymentOrderId);
                actionPanelPaymentOrderDetailFragment.setArguments(bundle);
                return actionPanelPaymentOrderDetailFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        private final PaymentOrderDetailViewModel getMPaymentOrderDetailViewModel() {
            return (PaymentOrderDetailViewModel) this.mPaymentOrderDetailViewModel.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mLoadingObserver$lambda$0(ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment, boolean z) {
            if (z) {
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding = actionPanelPaymentOrderDetailFragment.mBinding;
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding2 = null;
                if (screenActionPanelPaymentOrderDetailBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    screenActionPanelPaymentOrderDetailBinding = null;
                }
                screenActionPanelPaymentOrderDetailBinding.header.setVisibility(8);
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding3 = actionPanelPaymentOrderDetailFragment.mBinding;
                if (screenActionPanelPaymentOrderDetailBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    screenActionPanelPaymentOrderDetailBinding3 = null;
                }
                screenActionPanelPaymentOrderDetailBinding3.card.setVisibility(8);
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding4 = actionPanelPaymentOrderDetailFragment.mBinding;
                if (screenActionPanelPaymentOrderDetailBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    screenActionPanelPaymentOrderDetailBinding4 = null;
                }
                screenActionPanelPaymentOrderDetailBinding4.footer.setVisibility(8);
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding5 = actionPanelPaymentOrderDetailFragment.mBinding;
                if (screenActionPanelPaymentOrderDetailBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    screenActionPanelPaymentOrderDetailBinding5 = null;
                }
                screenActionPanelPaymentOrderDetailBinding5.ctaCancel.setVisibility(8);
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding6 = actionPanelPaymentOrderDetailFragment.mBinding;
                if (screenActionPanelPaymentOrderDetailBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    screenActionPanelPaymentOrderDetailBinding6 = null;
                }
                screenActionPanelPaymentOrderDetailBinding6.ctaGotoDashboard.setVisibility(8);
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding7 = actionPanelPaymentOrderDetailFragment.mBinding;
                if (screenActionPanelPaymentOrderDetailBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                } else {
                    screenActionPanelPaymentOrderDetailBinding2 = screenActionPanelPaymentOrderDetailBinding7;
                }
                screenActionPanelPaymentOrderDetailBinding2.ctaConfirm.setVisibility(8);
            }
            actionPanelPaymentOrderDetailFragment.setLoading(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mErrorRetryObserver$lambda$5(final ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment, final Function0 retry) {
            Intrinsics.checkNotNullParameter(retry, "retry");
            AlertDialog alertDialog = actionPanelPaymentOrderDetailFragment.mAlert;
            if (alertDialog == null) {
                MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
                View view = actionPanelPaymentOrderDetailFragment.getView();
                alertDialog = companion.showErrorWithRetry(view != null ? view.getContext() : null, MfError.INSTANCE.get(), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda11
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this.onBackPressed();
                    }
                }, new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        Function0.this.invoke();
                    }
                });
                if (alertDialog != null) {
                    alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda2
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this.mAlert = null;
                        }
                    });
                    alertDialog.setCanceledOnTouchOutside(false);
                } else {
                    alertDialog = null;
                }
            }
            actionPanelPaymentOrderDetailFragment.mAlert = alertDialog;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mPaymentOrderDetailObserver$lambda$12(final ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment, Triple triple) {
            Intrinsics.checkNotNullParameter(triple, "<destruct>");
            final PaymentOrder paymentOrder = (PaymentOrder) triple.component1();
            List<PaymentOrderDetailViewModel.SummaryEntry> list = (List) triple.component2();
            List<PaymentOrderDetailViewModel.TimelineEntry> list2 = (List) triple.component3();
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding = null;
            if (!ArraysKt.contains(new PaymentOrderStatus[]{PaymentOrderStatus.Draft, PaymentOrderStatus.Confirmed}, paymentOrder.getStatus())) {
                PaymentOrderDetailViewModel mPaymentOrderDetailViewModel = actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel();
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding2 = actionPanelPaymentOrderDetailFragment.mBinding;
                if (screenActionPanelPaymentOrderDetailBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                } else {
                    screenActionPanelPaymentOrderDetailBinding = screenActionPanelPaymentOrderDetailBinding2;
                }
                Context context = screenActionPanelPaymentOrderDetailBinding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                mPaymentOrderDetailViewModel.onCtaGotoDashboard(context);
                return;
            }
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding3 = actionPanelPaymentOrderDetailFragment.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding3 = null;
            }
            screenActionPanelPaymentOrderDetailBinding3.card.setContent(null);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding4 = actionPanelPaymentOrderDetailFragment.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding4 = null;
            }
            HeaderBaseMarkdown.setTitle$default(screenActionPanelPaymentOrderDetailBinding4.header, actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel().getDetailTitle(paymentOrder), 0, 2, null);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding5 = actionPanelPaymentOrderDetailFragment.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding5 = null;
            }
            HeaderBaseMarkdown.setMarkdown$default(screenActionPanelPaymentOrderDetailBinding5.header, actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel().getDetailSubtitle(paymentOrder), 0, null, 6, null);
            actionPanelPaymentOrderDetailFragment.setupSummary(list);
            actionPanelPaymentOrderDetailFragment.setupTimeline(paymentOrder, list2);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding6 = actionPanelPaymentOrderDetailFragment.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding6 = null;
            }
            screenActionPanelPaymentOrderDetailBinding6.header.setVisibility(0);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding7 = actionPanelPaymentOrderDetailFragment.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding7 = null;
            }
            screenActionPanelPaymentOrderDetailBinding7.card.setVisibility(0);
            int i = WhenMappings.$EnumSwitchMapping$0[paymentOrder.getStatus().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding8 = actionPanelPaymentOrderDetailFragment.mBinding;
                if (screenActionPanelPaymentOrderDetailBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    screenActionPanelPaymentOrderDetailBinding8 = null;
                }
                ButtonSimple buttonSimple = screenActionPanelPaymentOrderDetailBinding8.ctaGotoDashboard;
                ButtonSimple.setText$default(buttonSimple, actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel().getDetailCtaGotoDashboard(), false, 2, null);
                buttonSimple.setVisibility(0);
                return;
            }
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding9 = actionPanelPaymentOrderDetailFragment.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding9 = null;
            }
            ButtonSimple buttonSimple2 = screenActionPanelPaymentOrderDetailBinding9.ctaCancel;
            ButtonSimple.setText$default(buttonSimple2, actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel().getDetailCtaCancel(), false, 2, null);
            buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.mPaymentOrderDetailObserver$lambda$12$lambda$7$lambda$6(PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this, paymentOrder, view);
                }
            });
            buttonSimple2.setVisibility(0);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding10 = actionPanelPaymentOrderDetailFragment.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding10 = null;
            }
            ButtonSimple buttonSimple3 = screenActionPanelPaymentOrderDetailBinding10.ctaGotoDashboard;
            ButtonSimple.setText$default(buttonSimple3, actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel().getDetailCtaLater(), false, 2, null);
            buttonSimple3.setVisibility(0);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding11 = actionPanelPaymentOrderDetailFragment.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding11 = null;
            }
            ButtonSimple buttonSimple4 = screenActionPanelPaymentOrderDetailBinding11.ctaConfirm;
            ButtonSimple.setText$default(buttonSimple4, actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel().getDetailCtaConfirm(), false, 2, null);
            buttonSimple4.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.mPaymentOrderDetailObserver$lambda$12$lambda$10$lambda$9(PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this, paymentOrder, view);
                }
            });
            buttonSimple4.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mPaymentOrderDetailObserver$lambda$12$lambda$7$lambda$6(ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment, PaymentOrder paymentOrder, View view) {
            actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel().onCtaCancel(paymentOrder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mPaymentOrderDetailObserver$lambda$12$lambda$10$lambda$9(ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment, PaymentOrder paymentOrder, View view) {
            actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel().confirmPaymentOrder(paymentOrder.getId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mCancelPaymentOrderObserver$lambda$13(ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment, PaymentOrderDetailViewModel.CancelPaymentOrderData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            actionPanelPaymentOrderDetailFragment.cancelPaymentOrder(data);
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenActionPanelPaymentOrderDetailBinding inflate = ScreenActionPanelPaymentOrderDetailBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.mBinding = inflate;
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, getMPaymentOrderDetailViewModel().getDetailPageTitle(), false, 2, null);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding2 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding2 = null;
            }
            screenActionPanelPaymentOrderDetailBinding2.header.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24));
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding3 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding3 = null;
            }
            HeaderBaseMarkdown.setSubtitle$default(screenActionPanelPaymentOrderDetailBinding3.header, null, 0, 2, null);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding4 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding4 = null;
            }
            screenActionPanelPaymentOrderDetailBinding4.ctaCancel.setStyle(ButtonSimple.Style.Link.INSTANCE);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding5 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding5 = null;
            }
            ButtonSimple buttonSimple = screenActionPanelPaymentOrderDetailBinding5.ctaGotoDashboard;
            buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.onCreateView$lambda$15$lambda$14(PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this, view);
                }
            });
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding6 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                screenActionPanelPaymentOrderDetailBinding = screenActionPanelPaymentOrderDetailBinding6;
            }
            screenActionPanelPaymentOrderDetailBinding.ctaConfirm.setStyle(ButtonSimple.Style.Primary.INSTANCE);
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$15$lambda$14(ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment, View view) {
            PaymentOrderDetailViewModel mPaymentOrderDetailViewModel = actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mPaymentOrderDetailViewModel.onCtaGotoDashboard(context);
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            String str;
            Intrinsics.checkNotNullParameter(view, "view");
            getMPaymentOrderDetailViewModel().getLoadingLiveData().observe(getViewLifecycleOwner(), this.mLoadingObserver);
            getMPaymentOrderDetailViewModel().getErrorRetryLiveData().observe(getViewLifecycleOwner(), this.mErrorRetryObserver);
            getMPaymentOrderDetailViewModel().getPaymentOrderDetailLiveData().observe(getViewLifecycleOwner(), this.mPaymentOrderDetailObserver);
            getMPaymentOrderDetailViewModel().getCancelPaymentOrderLiveData().observe(getViewLifecycleOwner(), this.mCancelPaymentOrderObserver);
            PaymentOrderDetailViewModel mPaymentOrderDetailViewModel = getMPaymentOrderDetailViewModel();
            Bundle arguments = getArguments();
            if (arguments == null || (str = arguments.getString("PARAM_ID")) == null) {
                str = "";
            }
            mPaymentOrderDetailViewModel.getPaymentOrder(str);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding = null;
            }
            screenActionPanelPaymentOrderDetailBinding.card.setContent(null);
            super.onViewCreated(view, savedInstanceState);
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onResume() {
            String str;
            super.onResume();
            PaymentOrderDetailViewModel mPaymentOrderDetailViewModel = getMPaymentOrderDetailViewModel();
            Bundle arguments = getArguments();
            if (arguments == null || (str = arguments.getString("PARAM_ID")) == null) {
                str = "";
            }
            mPaymentOrderDetailViewModel.getPaymentOrder(str);
        }

        private final SelectionDetailedViewContent getEntry(Context context, String title, String text) {
            SelectionDetailedViewContent selectionDetailedViewContent = new SelectionDetailedViewContent(context, null, 0, 6, null);
            isNotAttached.infoboxStyle(selectionDetailedViewContent);
            SelectionDetailedViewContent.setHeader$default(selectionDetailedViewContent, title, false, 2, null);
            selectionDetailedViewContent.setText(text);
            selectionDetailedViewContent.getTextView().setTextIsSelectable(true);
            return selectionDetailedViewContent;
        }

        private final void setupSummary(List<PaymentOrderDetailViewModel.SummaryEntry> summary) {
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding = null;
            }
            Context context = screenActionPanelPaymentOrderDetailBinding.card.getContext();
            Intrinsics.checkNotNull(context);
            HeaderSection headerSection = new HeaderSection(context);
            headerSection.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0));
            headerSection.setTitle(getMPaymentOrderDetailViewModel().getDetailSummaryTitle());
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding2 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding2 = null;
            }
            screenActionPanelPaymentOrderDetailBinding2.card.addContent(headerSection);
            List<PaymentOrderDetailViewModel.SummaryEntry> list = summary;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (PaymentOrderDetailViewModel.SummaryEntry summaryEntry : list) {
                ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding3 = this.mBinding;
                if (screenActionPanelPaymentOrderDetailBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    screenActionPanelPaymentOrderDetailBinding3 = null;
                }
                screenActionPanelPaymentOrderDetailBinding3.card.addContent(getEntry(context, summaryEntry.getTitle(), summaryEntry.getText()));
                arrayList.add(Unit.INSTANCE);
            }
        }

        private final void setupTimeline(PaymentOrder paymentOrder, List<PaymentOrderDetailViewModel.TimelineEntry> timeline) {
            if (paymentOrder.getStatus() != PaymentOrderStatus.Confirmed) {
                return;
            }
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding = this.mBinding;
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding2 = null;
            if (screenActionPanelPaymentOrderDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding = null;
            }
            Context context = screenActionPanelPaymentOrderDetailBinding.card.getContext();
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, context.getResources().getDimensionPixelSize(R.dimen.dp1)));
            isNotAttached.setupMargins$default(view, null, Integer.valueOf(R.dimen.CommonMargin8), null, Integer.valueOf(R.dimen.CommonMargin8), 5, null);
            view.setBackgroundResource(com.moneyfarm.designSystem.R.color.InterfaceNeutralLight);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding3 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding3 = null;
            }
            screenActionPanelPaymentOrderDetailBinding3.card.addContent(view);
            Intrinsics.checkNotNull(context);
            HeaderSection headerSection = new HeaderSection(context);
            headerSection.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0));
            headerSection.setTitle(getMPaymentOrderDetailViewModel().getDetailTimelineTitle());
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding4 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding4 = null;
            }
            screenActionPanelPaymentOrderDetailBinding4.card.addContent(headerSection);
            List<PaymentOrderDetailViewModel.TimelineEntry> list = timeline;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (PaymentOrderDetailViewModel.TimelineEntry timelineEntry : list) {
                arrayList.add(new TimelineContent.ContentWrapper(timelineEntry.getHeader(), timelineEntry.getTitle(), timelineEntry.getSubtitle(), timelineEntry.getCta(), timelineEntry.getCtaCallback()));
            }
            ArrayList arrayList2 = arrayList;
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding5 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenActionPanelPaymentOrderDetailBinding5 = null;
            }
            ContentCard contentCard = screenActionPanelPaymentOrderDetailBinding5.card;
            TimelineContent timelineContent = new TimelineContent(context);
            TimelineContent.setContent$default(timelineContent, arrayList2, 0, 2, null);
            contentCard.addContent(timelineContent);
            ScreenActionPanelPaymentOrderDetailBinding screenActionPanelPaymentOrderDetailBinding6 = this.mBinding;
            if (screenActionPanelPaymentOrderDetailBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            } else {
                screenActionPanelPaymentOrderDetailBinding2 = screenActionPanelPaymentOrderDetailBinding6;
            }
            TextView textView = screenActionPanelPaymentOrderDetailBinding2.footer;
            textView.setText(getMPaymentOrderDetailViewModel().getDetailTimelineFooter());
            textView.setVisibility(0);
        }

        private final void cancelPaymentOrder(final PaymentOrderDetailViewModel.CancelPaymentOrderData data) {
            Context context = getContext();
            if (context == null) {
                return;
            }
            BottomSheetContent text = new BottomSheetContent(context).setHeader(data.getTitle()).setText(data.getSubtitle());
            final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(this), text, null, 2, null);
            BottomSheetContent.setButton$default(text, data.getCtaConfirm(), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.cancelPaymentOrder$lambda$29$lambda$27(PaymentOrderDetailActivity.ActionPanelPaymentOrderDetailFragment.this, data, view);
                }
            }, 4, null);
            BottomSheetContent.setButton$default(text, data.getCtaAbort(), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity$ActionPanelPaymentOrderDetailFragment$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomSheetDialog.this.dismiss();
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void cancelPaymentOrder$lambda$29$lambda$27(ActionPanelPaymentOrderDetailFragment actionPanelPaymentOrderDetailFragment, PaymentOrderDetailViewModel.CancelPaymentOrderData cancelPaymentOrderData, View view) {
            actionPanelPaymentOrderDetailFragment.getMPaymentOrderDetailViewModel().cancelPaymentOrder(cancelPaymentOrderData.getPaymentOrder().getId());
        }
    }
}
