package com.moneyfarm.core.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: BankAccountValidationOption.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¨\u0006\n"}, d2 = {"com/moneyfarm/core/model/BankAccountValidationOption$Companion$getBottomSheetUI$1$2", "Lcom/moneyfarm/core/model/BankAccountValidationOption;", "getHeader", "", "getFooter", "getSelectionViewStyle", "Lcom/moneyfarm/ui/SelectionBaseView$Style;", "onClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BankAccountValidationOption$Companion$getBottomSheetUI$1$2 implements BankAccountValidationOption {
    final /* synthetic */ LiveEvent<MfViewModel.ActivityEvent> $activityEventLiveEvent;
    final /* synthetic */ LiveEvent<AppRoute.RouteTo> $appRouterNavigationLiveEvent;
    final /* synthetic */ String $bankAccountId;

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public Function0<Unit> onClick() {
        final LiveEvent<MfViewModel.ActivityEvent> liveEvent = this.$activityEventLiveEvent;
        final LiveEvent<AppRoute.RouteTo> liveEvent2 = this.$appRouterNavigationLiveEvent;
        final String str = this.$bankAccountId;
        return new Function0() { // from class: com.moneyfarm.core.model.BankAccountValidationOption$Companion$getBottomSheetUI$1$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onClick$lambda$0;
                onClick$lambda$0 = BankAccountValidationOption$Companion$getBottomSheetUI$1$2.onClick$lambda$0(LiveEvent.this, liveEvent2, str);
                return onClick$lambda$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BankAccountValidationOption$Companion$getBottomSheetUI$1$2(LiveEvent<MfViewModel.ActivityEvent> liveEvent, LiveEvent<AppRoute.RouteTo> liveEvent2, String str) {
        this.$activityEventLiveEvent = liveEvent;
        this.$appRouterNavigationLiveEvent = liveEvent2;
        this.$bankAccountId = str;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: checked */
    public boolean getAccepted() {
        return super.getAccepted();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: enabled */
    public boolean get$enabled() {
        return super.get$enabled();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getBadge() {
        return super.getBadge();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getIcon */
    public int get$icon() {
        return super.get$icon();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: getText */
    public CharSequence get$text() {
        return super.get$text();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed, com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getType */
    public CellSelectionType mo20870getType() {
        return super.mo20870getType();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public CharSequence[] searchIn() {
        return super.searchIn();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showCheckbox() {
        return super.showCheckbox();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronDown() {
        return super.showChevronDown();
    }

    @Override // com.moneyfarm.core.model.BankAccountValidationOption, com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronRight() {
        return super.showChevronRight();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showRadioButton() {
        return super.showRadioButton();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public IconInterface stateIcon() {
        return super.stateIcon();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: getHeader */
    public String get$header() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13078getBankAccountVerifyUploadTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public String getFooter() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13076getBankAccountVerifyUploadDescriptionJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public SelectionBaseView.Style getSelectionViewStyle() {
        return SelectionBaseView.Style.Neutral;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$0(LiveEvent liveEvent, LiveEvent liveEvent2, String str) {
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToAddBankAccountCallback("?bankAccountId=" + str));
        return Unit.INSTANCE;
    }
}
