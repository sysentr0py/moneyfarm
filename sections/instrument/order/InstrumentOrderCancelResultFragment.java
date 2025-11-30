package com.moneyfarm.sections.instrument.order;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenInstrumentOrderCancelResultBinding;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.instrument.order.model.OrderResultStatus;
import com.moneyfarm.sections.instrument.order.model.OrderResultUIModel;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.sections.instrument.order.navigation.OrderRoute;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIcon;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentOrderCancelResultFragment.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/InstrumentOrderCancelResultFragment;", "Lcom/moneyfarm/sections/instrument/order/InstrumentOrderAbsNavigationFlowFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenInstrumentOrderCancelResultBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenInstrumentOrderCancelResultBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenInstrumentOrderCancelResultBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "setUI", "setAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentOrderCancelResultFragment extends InstrumentOrderAbsNavigationFlowFragment {
    public static final int $stable = 8;
    public ScreenInstrumentOrderCancelResultBinding binding;

    /* compiled from: InstrumentOrderCancelResultFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrderResultStatus.values().length];
            try {
                iArr[OrderResultStatus.Executed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderResultStatus.Accepted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderResultStatus.Pending.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrderResultStatus.Rejected.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final ScreenInstrumentOrderCancelResultBinding getBinding() {
        ScreenInstrumentOrderCancelResultBinding screenInstrumentOrderCancelResultBinding = this.binding;
        if (screenInstrumentOrderCancelResultBinding != null) {
            return screenInstrumentOrderCancelResultBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenInstrumentOrderCancelResultBinding screenInstrumentOrderCancelResultBinding) {
        Intrinsics.checkNotNullParameter(screenInstrumentOrderCancelResultBinding, "<set-?>");
        this.binding = screenInstrumentOrderCancelResultBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenInstrumentOrderCancelResultBinding inflate = ScreenInstrumentOrderCancelResultBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        LinearLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        onInflateView(root);
        LinearLayout root2 = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupToolbar(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13990getInstrumentOrderCancelTitleJxLJQgU(), new MfSParam[0]), true);
        setUI();
        setAction();
    }

    @Override // com.moneyfarm.sections.instrument.order.InstrumentOrderAbsNavigationFlowFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    private final void setUI() {
        Pair pair;
        OrderResultStatus status;
        ScreenInstrumentOrderCancelResultBinding binding = getBinding();
        HeaderIcon headerIcon = binding.header;
        OrderResultUIModel orderResult = getViewModel().getOrderResult();
        if (orderResult != null && (status = orderResult.getStatus()) != null) {
            int animation = status.getAnimation();
            LottieAnimationParam[] customAnimationParam = status.getCustomAnimationParam();
            headerIcon.setAnimation(animation, false, 1, 200L, (LottieAnimationParam[]) Arrays.copyOf(customAnimationParam, customAnimationParam.length));
            headerIcon.setIconSize(R.dimen.HeaderIconMediumHeight, -2);
        }
        OrderResultUIModel orderResult2 = getViewModel().getOrderResult();
        headerIcon.setSubtitle(orderResult2 != null ? orderResult2.getTitle() : null, 1);
        OrderResultUIModel orderResult3 = getViewModel().getOrderResult();
        headerIcon.setCaption(orderResult3 != null ? orderResult3.getDescription() : null, 1);
        headerIcon.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
        OrderResultUIModel orderResult4 = getViewModel().getOrderResult();
        OrderResultStatus status2 = orderResult4 != null ? orderResult4.getStatus() : null;
        int i = status2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status2.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14006getInstrumentOrderGoToPortfolioButtonJxLJQgU()), ButtonSimple.Style.Secondary.INSTANCE);
        } else if (i == 4) {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14072getInstrumentOrderTryAgainButtonJxLJQgU()), ButtonSimple.Style.Primary.INSTANCE);
        } else {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14072getInstrumentOrderTryAgainButtonJxLJQgU()), ButtonSimple.Style.Primary.INSTANCE);
        }
        String m12710unboximpl = ((MfSSmithersKey) pair.component1()).m12710unboximpl();
        ButtonSimple.Style style = (ButtonSimple.Style) pair.component2();
        ButtonSimple buttonSimple = binding.doneButton;
        buttonSimple.setStyle(style);
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(m12710unboximpl, new MfSParam[0]), false, 2, null);
    }

    private final void setAction() {
        getBinding().doneButton.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderCancelResultFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InstrumentOrderCancelResultFragment.setAction$lambda$7$lambda$6(InstrumentOrderCancelResultFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAction$lambda$7$lambda$6(InstrumentOrderCancelResultFragment instrumentOrderCancelResultFragment, View view) {
        String id;
        String id2;
        OrderResultUIModel orderResult = instrumentOrderCancelResultFragment.getViewModel().getOrderResult();
        OrderResultStatus status = orderResult != null ? orderResult.getStatus() : null;
        int i = status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            instrumentOrderCancelResultFragment.finishActivity();
            return;
        }
        if (i == 4) {
            OrderUIModel order = instrumentOrderCancelResultFragment.getViewModel().getOrder();
            if (order != null && (id = order.getId()) != null) {
                NavigationFlow.goToRoute$default(instrumentOrderCancelResultFragment, new OrderRoute.OrderDetail(id), null, 2, null);
                return;
            } else {
                instrumentOrderCancelResultFragment.finishActivity();
                return;
            }
        }
        OrderUIModel order2 = instrumentOrderCancelResultFragment.getViewModel().getOrder();
        if (order2 != null && (id2 = order2.getId()) != null) {
            NavigationFlow.goToRoute$default(instrumentOrderCancelResultFragment, new OrderRoute.OrderDetail(id2), null, 2, null);
        } else {
            instrumentOrderCancelResultFragment.finishActivity();
        }
    }
}
