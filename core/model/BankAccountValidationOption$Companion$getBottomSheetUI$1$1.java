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
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, d2 = {"com/moneyfarm/core/model/BankAccountValidationOption$Companion$getBottomSheetUI$1$1", "Lcom/moneyfarm/core/model/BankAccountValidationOption;", "getBadge", "", "getHeader", "getFooter", "onClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BankAccountValidationOption$Companion$getBottomSheetUI$1$1 implements BankAccountValidationOption {
    final /* synthetic */ LiveEvent<MfViewModel.ActivityEvent> $activityEventLiveEvent;
    final /* synthetic */ LiveEvent<AppRoute.RouteTo> $appRouterNavigationLiveEvent;
    final /* synthetic */ String $bankAccountId;
    final /* synthetic */ String $destination;
    final /* synthetic */ boolean $statementUploadEnabled;

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public Function0<Unit> onClick() {
        final LiveEvent<MfViewModel.ActivityEvent> liveEvent = this.$activityEventLiveEvent;
        final LiveEvent<AppRoute.RouteTo> liveEvent2 = this.$appRouterNavigationLiveEvent;
        final String str = this.$bankAccountId;
        final String str2 = this.$destination;
        return new Function0() { // from class: com.moneyfarm.core.model.BankAccountValidationOption$Companion$getBottomSheetUI$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onClick$lambda$1;
                onClick$lambda$1 = BankAccountValidationOption$Companion$getBottomSheetUI$1$1.onClick$lambda$1(LiveEvent.this, liveEvent2, str, str2);
                return onClick$lambda$1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BankAccountValidationOption$Companion$getBottomSheetUI$1$1(boolean z, LiveEvent<MfViewModel.ActivityEvent> liveEvent, LiveEvent<AppRoute.RouteTo> liveEvent2, String str, String str2) {
        this.$statementUploadEnabled = z;
        this.$activityEventLiveEvent = liveEvent;
        this.$appRouterNavigationLiveEvent = liveEvent2;
        this.$bankAccountId = str;
        this.$destination = str2;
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

    @Override // com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getIcon */
    public int get$icon() {
        return super.get$icon();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public SelectionBaseView.Style getSelectionViewStyle() {
        return super.getSelectionViewStyle();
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
    public String getBadge() {
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13074getBankAccountVerifyTransferLabelJxLJQgU(), new MfSParam[0]);
        if (this.$statementUploadEnabled) {
            return m12700smithersCeaDx_A;
        }
        return null;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: getHeader */
    public String get$header() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13075getBankAccountVerifyTransferTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public String getFooter() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13073getBankAccountVerifyTransferDescriptionJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$1(LiveEvent liveEvent, LiveEvent liveEvent2, String str, String str2) {
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToAddMoneyCallback("?source=" + str + "&method=bank-transfer&frequency=one-off&destination=" + str2));
        return Unit.INSTANCE;
    }
}
