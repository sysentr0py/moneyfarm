package com.moneyfarm.sections.account.account;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.AboutActivity;
import com.moneyfarm.sections.account.account.models.AccountFooterViewHolderModel;
import com.moneyfarm.sections.account.account.models.AccountItemViewHolderModel;
import com.moneyfarm.sections.account.account.models.AccountPackageViewHolderModel;
import com.moneyfarm.sections.account.billing.BillingActivity;
import com.moneyfarm.sections.account.documents.DocumentsActivity;
import com.moneyfarm.sections.account.invite.InviteActivity;
import com.moneyfarm.sections.account.manageaccount.ManageAccountActivity;
import com.moneyfarm.sections.account.pension.PensionInboxActivity;
import com.moneyfarm.sections.account.security.SecurityActivity;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.tools.Flavor;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedCardSlice;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AccountViewModel.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001<B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0012\u0010#\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0012\u0010$\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0006\u0010%\u001a\u00020 J\u0018\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00100\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00101\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00102\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00103\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00104\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00105\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00106\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00107\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00150\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u001c0\u001c0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00188F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001a¨\u0006="}, d2 = {"Lcom/moneyfarm/sections/account/account/AccountViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "interoperabilityDelegate", "Lcom/moneyfarm/sections/account/account/AccountViewModel$InteroperabilityDelegate;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/sections/account/account/AccountViewModel$InteroperabilityDelegate;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "_packageFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/account/account/models/AccountPackageViewHolderModel;", "packageFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPackageFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "mItemsLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel;", "kotlin.jvm.PlatformType", "itemsLiveData", "Landroidx/lifecycle/LiveData;", "getItemsLiveData", "()Landroidx/lifecycle/LiveData;", "mFooterLiveData", "Lcom/moneyfarm/sections/account/account/models/AccountFooterViewHolderModel;", "footerLiveData", "getFooterLiveData", "updatePackage", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "updateFooter", "updateAccountItems", "onStart", "isAddFundsCtaVisible", "", "investedAmount", "", "progress", "", "onClickAdviceCentre", "context", "Landroid/content/Context;", "onClickFundingDetails", "onClickDocuments", "onClickPensionInbox", "onClickBilling", "onClickSecurity", "onClickAboutUs", "onClickInviteAFriend", "onClickManageAccount", "onClickRateApp", "uniconsIcon", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "InteroperabilityDelegate", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AccountViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<AccountPackageViewHolderModel> _packageFlow;
    private final AppRouter appRouter;
    private final InteroperabilityDelegate interoperabilityDelegate;
    private final MutableLiveData<AccountFooterViewHolderModel> mFooterLiveData;
    private final MutableLiveData<AccountItemViewHolderModel> mItemsLiveData;
    private final StateFlow<AccountPackageViewHolderModel> packageFlow;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    /* compiled from: AccountViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/account/account/AccountViewModel$InteroperabilityDelegate;", "", "onClickLogout", "", "onClickThemes", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface InteroperabilityDelegate {
        void onClickLogout();

        void onClickThemes();
    }

    /* compiled from: AccountViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PackageType.values().length];
            try {
                iArr[PackageType.Undefined.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackageType.Core.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackageType.Premium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackageType.Private.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlatformEntity.values().length];
            try {
                iArr2[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private final boolean isAddFundsCtaVisible(double investedAmount, float progress) {
        if (investedAmount == 0.0d) {
            return true;
        }
        if (investedAmount > 100000.0d || progress < 0.8f) {
            return investedAmount > 100000.0d && progress >= 0.9f;
        }
        return true;
    }

    public AccountViewModel(UserDataSource userDataSource, Trackers trackers, InteroperabilityDelegate interoperabilityDelegate, AppRouter appRouter) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(interoperabilityDelegate, "interoperabilityDelegate");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        this.userDataSource = userDataSource;
        this.trackers = trackers;
        this.interoperabilityDelegate = interoperabilityDelegate;
        this.appRouter = appRouter;
        MutableStateFlow<AccountPackageViewHolderModel> MutableStateFlow = StateFlowKt.MutableStateFlow(new AccountPackageViewHolderModel(ViewHolderState.NOT_READY, null, null, 0, null, 30, null));
        this._packageFlow = MutableStateFlow;
        this.packageFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.mItemsLiveData = new MutableLiveData<>(new AccountItemViewHolderModel(ViewHolderState.NOT_READY, null, 2, null));
        this.mFooterLiveData = new MutableLiveData<>(new AccountFooterViewHolderModel(ViewHolderState.NOT_READY, null, null, 6, null));
    }

    public final StateFlow<AccountPackageViewHolderModel> getPackageFlow() {
        return this.packageFlow;
    }

    public final LiveData<AccountItemViewHolderModel> getItemsLiveData() {
        return this.mItemsLiveData;
    }

    public final LiveData<AccountFooterViewHolderModel> getFooterLiveData() {
        return this.mFooterLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePackage(UserEntity user) {
        AccountPackageViewHolderModel accountPackageViewHolderModel;
        UserEntity.CustomerPackage customerPackage;
        MutableStateFlow<AccountPackageViewHolderModel> mutableStateFlow = this._packageFlow;
        Pair pair = null;
        PackageType customerPackage2 = (user == null || (customerPackage = user.getCustomerPackage()) == null) ? null : customerPackage.getCustomerPackage();
        if (!FeatureProviders.INSTANCE.isEnabled(new Feature.Pricing2025ActivePackage())) {
            customerPackage2 = null;
        }
        int i = customerPackage2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[customerPackage2.ordinal()];
        if (i != -1 && i != 1) {
            if (i == 2) {
                pair = TuplesKt.to(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14496getPackagesCoreJxLJQgU(), new MfSParam[0]), Integer.valueOf(R.drawable.illustration_packages_core));
            } else if (i == 3) {
                pair = TuplesKt.to(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14534getPackagesPremiumJxLJQgU(), new MfSParam[0]), Integer.valueOf(R.drawable.illustration_packages_premium));
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14535getPackagesPrivateJxLJQgU(), new MfSParam[0]), Integer.valueOf(R.drawable.illustration_packages_private));
            }
        }
        if (pair != null) {
            accountPackageViewHolderModel = new AccountPackageViewHolderModel(ViewHolderState.READY, (String) pair.component1(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12817getAccountWealthTierSubtitleJxLJQgU(), new MfSParam[0]), ((Number) pair.component2()).intValue(), new Function0() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit updatePackage$lambda$2$lambda$1;
                    updatePackage$lambda$2$lambda$1 = AccountViewModel.updatePackage$lambda$2$lambda$1(AccountViewModel.this);
                    return updatePackage$lambda$2$lambda$1;
                }
            });
        } else {
            accountPackageViewHolderModel = new AccountPackageViewHolderModel(ViewHolderState.NOT_READY, null, null, 0, null, 30, null);
        }
        mutableStateFlow.tryEmit(accountPackageViewHolderModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updatePackage$lambda$2$lambda$1(AccountViewModel accountViewModel) {
        accountViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToPackages());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFooter(UserEntity user) {
        UserEntity.Contacts contacts;
        MutableLiveData<AccountFooterViewHolderModel> mutableLiveData = this.mFooterLiveData;
        ViewHolderState viewHolderState = ViewHolderState.READY;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12720getAccountAppVersionJxLJQgU(), new MfSParam(MfSParam.Key.VersionName.INSTANCE, BuildConfig.VERSION_NAME), new MfSParam((MfSParam.Key) MfSParam.Key.VersionCode.INSTANCE, BuildConfig.VERSION_CODE));
        String str = null;
        if (DevelopmentToolsKt.notIsFlavor(Flavor.PlayStore)) {
            String externalId = user != null ? user.getExternalId() : null;
            if (user != null && (contacts = user.getContacts()) != null) {
                str = contacts.getEmail();
            }
            str = "UserID: " + externalId + "\nEmail: " + str;
        }
        mutableLiveData.setValue(new AccountFooterViewHolderModel(viewHolderState, m12700smithersCeaDx_A, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAccountItems(UserEntity user) {
        ViewHolderCellSelectionDetailedCardSlice.UniconsIconParams uniconsIcon;
        boolean hasAccounts = isNotAttached.hasAccounts(user);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (user != null && hasAccounts) {
            linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12718getAccountAdviceCentreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12719getAccountAdviceCentreSubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("golf-hole")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AccountViewModel.updateAccountItems$lambda$28$lambda$3(AccountViewModel.this, view);
                }
            }, 88, null));
            if (user.getPlatform() == PlatformEntity.GB) {
                linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12774getAccountPensionTransfersJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12784getAccountPensionTransfersSubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("mail-01")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AccountViewModel.updateAccountItems$lambda$28$lambda$4(AccountViewModel.this, view);
                    }
                }, 88, null));
            }
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12757getAccountFundingDetailsJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12758getAccountFundingDetailsSubtitleJxLJQgU(), new MfSParam[0]);
            int i = WhenMappings.$EnumSwitchMapping$1[user.getPlatform().ordinal()];
            if (i == 1) {
                uniconsIcon = uniconsIcon(HugeIcons.INSTANCE.getIcon("euro-square"));
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                uniconsIcon = uniconsIcon(HugeIcons.INSTANCE.getIcon("pound-square"));
            }
            linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, 0, null, false, uniconsIcon, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AccountViewModel.updateAccountItems$lambda$28$lambda$6(AccountViewModel.this, view);
                }
            }, 88, null));
            linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12732getAccountDocumentsJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12744getAccountDocumentsSubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("file-01")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AccountViewModel.updateAccountItems$lambda$28$lambda$8(AccountViewModel.this, view);
                }
            }, 88, null));
            linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12723getAccountBillingJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12731getAccountBillingSubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("invoice-01")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AccountViewModel.updateAccountItems$lambda$28$lambda$10(AccountViewModel.this, view);
                }
            }, 88, null));
            linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.Spacer());
        }
        linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12763getAccountManageAccountJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12773getAccountManageAccountSubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("settings-02")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountViewModel.updateAccountItems$lambda$28$lambda$13(AccountViewModel.this, view);
            }
        }, 88, null));
        linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12789getAccountSecurityJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12790getAccountSecuritySubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("lock")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountViewModel.updateAccountItems$lambda$28$lambda$15(AccountViewModel.this, view);
            }
        }, 88, null));
        linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12711getAccountAboutUsJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12716getAccountAboutUsSubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("shield-01")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountViewModel.updateAccountItems$lambda$28$lambda$17(AccountViewModel.this, view);
            }
        }, 88, null));
        linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.Spacer());
        linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12759getAccountInviteJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12760getAccountInviteSubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("gift")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountViewModel.updateAccountItems$lambda$28$lambda$20(AccountViewModel.this, view);
            }
        }, 88, null));
        String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12721getAccountAppearanceJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12722getAccountAppearanceSubtitleJxLJQgU(), new MfSParam[0]);
        int i2 = com.moneyfarm.designSystem.R.color.AccentBasePrimaryRegular;
        linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(m12700smithersCeaDx_A3, m12700smithersCeaDx_A4, 0, Integer.valueOf(i2), false, uniconsIcon(HugeIcons.INSTANCE.getIcon("paint-board")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountViewModel.updateAccountItems$lambda$28$lambda$22(AccountViewModel.this, view);
            }
        }, 64, null));
        String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12785getAccountRateAndroidJxLJQgU(), new MfSParam[0]);
        linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(m12700smithersCeaDx_A5, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12788getAccountRateSubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("star")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountViewModel.updateAccountItems$lambda$28$lambda$24(AccountViewModel.this, view);
            }
        }, 72, null));
        String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12761getAccountLogoutJxLJQgU(), new MfSParam[0]);
        linkedHashSet.add(new AccountItemViewHolderModel.SectionItem.ClickableItem(m12700smithersCeaDx_A6, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12762getAccountLogoutSubtitleJxLJQgU(), new MfSParam[0]), 0, null, false, uniconsIcon(HugeIcons.INSTANCE.getIcon("logout-03")), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountViewModel$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountViewModel.updateAccountItems$lambda$28$lambda$26(AccountViewModel.this, view);
            }
        }, 72, null));
        this.mItemsLiveData.setValue(new AccountItemViewHolderModel(ViewHolderState.READY, CollectionsKt.toList(linkedHashSet)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$3(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickAdviceCentre(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$4(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickPensionInbox(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$6(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickFundingDetails(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$8(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickDocuments(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$10(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickBilling(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$13(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickManageAccount(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$15(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickSecurity(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$17(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickAboutUs(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$20(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickInviteAFriend(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$22(AccountViewModel accountViewModel, View view) {
        accountViewModel.interoperabilityDelegate.onClickThemes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$24(AccountViewModel accountViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        accountViewModel.onClickRateApp(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccountItems$lambda$28$lambda$26(AccountViewModel accountViewModel, View view) {
        accountViewModel.interoperabilityDelegate.onClickLogout();
    }

    public final void onStart() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AccountViewModel$onStart$1(this, null), 3, null);
    }

    private final void onClickAdviceCentre(Context context) {
        AppRouter.navigateTo$default(this.appRouter, context, new AppRoute.RouteToAdviceCentre(), false, 4, null);
    }

    private final void onClickFundingDetails(Context context) {
        AppRouter.navigateTo$default(this.appRouter, context, new AppRoute.RouteToFundingDetails(), false, 4, null);
    }

    private final void onClickDocuments(Context context) {
        DocumentsActivity.INSTANCE.launch(context);
    }

    private final void onClickPensionInbox(Context context) {
        PensionInboxActivity.INSTANCE.launch(context);
    }

    private final void onClickBilling(Context context) {
        BillingActivity.INSTANCE.launch(context);
    }

    private final void onClickSecurity(Context context) {
        SecurityActivity.INSTANCE.launch(context);
    }

    private final void onClickAboutUs(Context context) {
        AboutActivity.INSTANCE.launch(context);
    }

    private final void onClickInviteAFriend(Context context) {
        InviteActivity.INSTANCE.launch(context);
    }

    private final void onClickManageAccount(Context context) {
        ManageAccountActivity.INSTANCE.launch(context);
    }

    private final void onClickRateApp(Context context) {
        this.trackers.trackEvent(new TrackableEvent.RateApp());
        String packageName = context.getPackageName();
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(IConstantsKt.STORE_APP_PATH + packageName)));
        } catch (ActivityNotFoundException unused) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(IConstantsKt.STORE_URL_PATH + packageName)));
        }
    }

    private final ViewHolderCellSelectionDetailedCardSlice.UniconsIconParams uniconsIcon(IconInterface icon) {
        return new ViewHolderCellSelectionDetailedCardSlice.UniconsIconParams(icon, 20, 0, com.moneyfarm.designSystem.R.color.AccentBasePrimaryRegular, false, null, 48, null);
    }
}
