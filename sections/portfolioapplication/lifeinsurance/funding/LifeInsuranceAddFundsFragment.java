package com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenLifeInsuranceAddFundsBinding;
import com.moneyfarm.databinding.ScreenLifeInsuranceContactUsSectionBinding;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CopyPasteInfo;
import com.moneyfarm.ui.common.ContentCard;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: LifeInsuranceAddFundsFragment.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u001b\u0010\u0005\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/funding/LifeInsuranceAddFundsFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/funding/LifeInsuranceAddFundsViewModel;", "<init>", "()V", "viewModel", "getViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/funding/LifeInsuranceAddFundsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "binding", "Lcom/moneyfarm/databinding/ScreenLifeInsuranceAddFundsBinding;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceAddFundsFragment extends AbsLifeInsuranceStepFragment<LifeInsuranceAddFundsViewModel> {
    public static final int $stable = 8;
    private ScreenLifeInsuranceAddFundsBinding binding;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public LifeInsuranceAddFundsFragment() {
        final LifeInsuranceAddFundsFragment lifeInsuranceAddFundsFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding.LifeInsuranceAddFundsFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = LifeInsuranceAddFundsFragment.viewModel_delegate$lambda$0(LifeInsuranceAddFundsFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding.LifeInsuranceAddFundsFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LifeInsuranceAddFundsViewModel>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding.LifeInsuranceAddFundsFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding.LifeInsuranceAddFundsViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LifeInsuranceAddFundsViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsuranceAddFundsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    public LifeInsuranceAddFundsViewModel getViewModel() {
        return (LifeInsuranceAddFundsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(LifeInsuranceAddFundsFragment lifeInsuranceAddFundsFragment) {
        return ParametersHolderKt.parametersOf(lifeInsuranceAddFundsFragment.getArguments());
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14149getLifeInsuranceBreadcrumbsAddFundsTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenLifeInsuranceAddFundsBinding inflate = ScreenLifeInsuranceAddFundsBinding.inflate(inflater, container, false);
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
        String str;
        LifeInsuranceEntity.Payment payment;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenLifeInsuranceAddFundsBinding screenLifeInsuranceAddFundsBinding = this.binding;
        if (screenLifeInsuranceAddFundsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceAddFundsBinding = null;
        }
        screenLifeInsuranceAddFundsBinding.title.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14169getLifeInsuranceOnboardingPageAddFundsTitleJxLJQgU(), new MfSParam[0]));
        ScreenLifeInsuranceAddFundsBinding screenLifeInsuranceAddFundsBinding2 = this.binding;
        if (screenLifeInsuranceAddFundsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceAddFundsBinding2 = null;
        }
        screenLifeInsuranceAddFundsBinding2.description.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14167getLifeInsuranceOnboardingPageAddFundsDescriptionJxLJQgU(), new MfSParam[0]));
        ScreenLifeInsuranceAddFundsBinding screenLifeInsuranceAddFundsBinding3 = this.binding;
        if (screenLifeInsuranceAddFundsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceAddFundsBinding3 = null;
        }
        ScreenLifeInsuranceContactUsSectionBinding contactUs = screenLifeInsuranceAddFundsBinding3.contactUs;
        Intrinsics.checkNotNullExpressionValue(contactUs, "contactUs");
        setup(contactUs);
        ScreenLifeInsuranceAddFundsBinding screenLifeInsuranceAddFundsBinding4 = this.binding;
        if (screenLifeInsuranceAddFundsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceAddFundsBinding4 = null;
        }
        NotificationView notificationView = screenLifeInsuranceAddFundsBinding4.errorNotification;
        NotificationView.setStyle$default(notificationView, NotificationType.Error.INSTANCE, false, false, 6, null);
        notificationView.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13921getGenericPlaceholderApiFailureSaveAlertErrorMessageJxLJQgU(), new MfSParam[0]));
        ScreenLifeInsuranceAddFundsBinding screenLifeInsuranceAddFundsBinding5 = this.binding;
        if (screenLifeInsuranceAddFundsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceAddFundsBinding5 = null;
        }
        NotificationView notificationView2 = screenLifeInsuranceAddFundsBinding5.expirationNotification;
        NotificationView.setStyle$default(notificationView2, NotificationType.Info.INSTANCE, false, false, 6, null);
        notificationView2.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14166getLifeInsuranceOnboardingPageAddFundsDaysLeftJxLJQgU(), new MfSParam[0]));
        ScreenLifeInsuranceAddFundsBinding screenLifeInsuranceAddFundsBinding6 = this.binding;
        if (screenLifeInsuranceAddFundsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceAddFundsBinding6 = null;
        }
        ButtonSimple buttonSimple = screenLifeInsuranceAddFundsBinding6.cta;
        buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14165getLifeInsuranceOnboardingPageAddFundsCtaConfirmJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding.LifeInsuranceAddFundsFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceAddFundsFragment.onViewCreated$lambda$4$lambda$3(LifeInsuranceAddFundsFragment.this, view2);
            }
        });
        ScreenLifeInsuranceAddFundsBinding screenLifeInsuranceAddFundsBinding7 = this.binding;
        if (screenLifeInsuranceAddFundsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceAddFundsBinding7 = null;
        }
        ContentCard contentCard = screenLifeInsuranceAddFundsBinding7.contentCardDetails;
        contentCard.setContentPadding(Integer.valueOf(R.dimen.dp0), Integer.valueOf(R.dimen.CommonMargin8), Integer.valueOf(R.dimen.dp0), Integer.valueOf(R.dimen.CommonMargin8));
        ContentCard.setContentDivider$default(contentCard, null, 0, 1, null);
        TextView textView = new TextView(contentCard.getContext());
        textView.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14164getLifeInsuranceOnboardingPageAddFundsBankTransferTitleJxLJQgU(), new MfSParam[0]));
        DSExtensionsKt.setTextStyle(textView, Integer.valueOf(com.moneyfarm.designSystem.R.style.Label2));
        DSExtensionsKt.setTextColorRes(textView, com.moneyfarm.designSystem.R.color.TextTitleRegular);
        TextView textView2 = textView;
        isNotAttached.setPaddingRes(textView2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8));
        contentCard.addContent(textView2);
        Context context = contentCard.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CopyPasteInfo copyPasteInfo = new CopyPasteInfo(context);
        copyPasteInfo.setLabel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14158x9d61c07b(), new MfSParam[0]));
        copyPasteInfo.setValue(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14159xf62705f8(), new MfSParam[0]));
        contentCard.addContent(copyPasteInfo);
        Context context2 = contentCard.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CopyPasteInfo copyPasteInfo2 = new CopyPasteInfo(context2);
        copyPasteInfo2.setLabel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14162x38442755(), new MfSParam[0]));
        LifeInsuranceEntity currentLifeInsuranceEntity = getParentViewModel().getCurrentLifeInsuranceEntity();
        if (currentLifeInsuranceEntity == null || (payment = currentLifeInsuranceEntity.getPayment()) == null || (str = payment.getReference()) == null) {
            str = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
        }
        copyPasteInfo2.setValue(str);
        contentCard.addContent(copyPasteInfo2);
        Context context3 = contentCard.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        CopyPasteInfo copyPasteInfo3 = new CopyPasteInfo(context3);
        copyPasteInfo3.setLabel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14157xa88ef79c(), new MfSParam[0]));
        copyPasteInfo3.setValue(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, getViewModel().getBankTransferAmount(), false, null, 6, null));
        contentCard.addContent(copyPasteInfo3);
        Context context4 = contentCard.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        CopyPasteInfo copyPasteInfo4 = new CopyPasteInfo(context4);
        copyPasteInfo4.setLabel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14160x8251d22e(), new MfSParam[0]));
        copyPasteInfo4.setValue(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14161xdb1717ab(), new MfSParam[0]));
        contentCard.addContent(copyPasteInfo4);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new LifeInsuranceAddFundsFragment$onViewCreated$5(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4$lambda$3(LifeInsuranceAddFundsFragment lifeInsuranceAddFundsFragment, View view) {
        lifeInsuranceAddFundsFragment.getViewModel().markPaymentCreated();
    }
}
