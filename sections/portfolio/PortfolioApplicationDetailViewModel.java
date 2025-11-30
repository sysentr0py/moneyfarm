package com.moneyfarm.sections.portfolio;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.data.p002enum.PortfolioAction;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.NotificationUiModel;
import com.moneyfarm.ui.models.UiModelCta;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: PortfolioApplicationDetailViewModel.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003'()B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\"\u001a\u00020\u001cJ\b\u0010#\u001a\u00020\u001cH\u0002J\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u001c\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "arguments", "Landroid/os/Bundle;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Landroid/os/Bundle;)V", "applicationId", "", "lifeInsuranceStatus", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "applicationName", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "mUiStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$UiState;", "uiStateLiveData", "Landroidx/lifecycle/LiveData;", "getUiStateLiveData", "()Landroidx/lifecycle/LiveData;", "mActionsLiveData", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ActionsRow;", "actionsLiveData", "getActionsLiveData", "mRenameLiveData", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "renameLiveData", "getRenameLiveData", "mDeleteLiveData", "deleteLiveData", "getDeleteLiveData", "setupApplication", "setupOverflowMenu", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "ActionsRow", "UiState", "ApplicationDetailAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioApplicationDetailViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final LiveData<ActionsRow> actionsLiveData;
    private final String applicationId;
    private final String applicationName;
    private final LiveData<LiveDataResult<Unit>> deleteLiveData;
    private final LifeInsuranceEntity.Status lifeInsuranceStatus;
    private final MutableLiveData<ActionsRow> mActionsLiveData;
    private final MutableLiveData<LiveDataResult<Unit>> mDeleteLiveData;
    private final MutableLiveData<LiveDataResult<Unit>> mRenameLiveData;
    private final MutableLiveData<UiState> mUiStateLiveData;
    private final ProductEntity product;
    private final LiveData<LiveDataResult<Unit>> renameLiveData;
    private final LiveData<UiState> uiStateLiveData;
    private final UserDataSource userDataSource;

    /* compiled from: PortfolioApplicationDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (r5 == null) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PortfolioApplicationDetailViewModel(UserDataSource userDataSource, Bundle bundle) {
        LifeInsuranceEntity.Status status;
        ProductEntity productEntity;
        Object obj;
        String string;
        Object obj2;
        String string2;
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
        String str = "";
        this.applicationId = (bundle == null || (string2 = bundle.getString("PARAM_ID")) == null) ? "" : string2;
        if (bundle != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                obj2 = bundle.getSerializable(PortfolioExtrasKeys.PARAM_LIFE_INSURANCE_STATUS, LifeInsuranceEntity.Status.class);
            } else {
                Object serializable = bundle.getSerializable(PortfolioExtrasKeys.PARAM_LIFE_INSURANCE_STATUS);
                obj2 = (Serializable) ((LifeInsuranceEntity.Status) (serializable instanceof LifeInsuranceEntity.Status ? serializable : null));
            }
            status = (LifeInsuranceEntity.Status) obj2;
        } else {
            status = null;
        }
        this.lifeInsuranceStatus = status;
        if (bundle != null && (string = bundle.getString(PortfolioExtrasKeys.PARAM_NAME)) != null) {
            str = string;
        }
        this.applicationName = str;
        if (bundle != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                obj = bundle.getSerializable("PARAM_PRODUCT", ProductEntity.class);
            } else {
                Object serializable2 = bundle.getSerializable("PARAM_PRODUCT");
                obj = (Serializable) ((ProductEntity) (serializable2 instanceof ProductEntity ? serializable2 : null));
            }
            productEntity = (ProductEntity) obj;
        }
        productEntity = ProductEntity.Unknown;
        this.product = productEntity;
        MutableLiveData<UiState> mutableLiveData = new MutableLiveData<>();
        this.mUiStateLiveData = mutableLiveData;
        this.uiStateLiveData = mutableLiveData;
        MutableLiveData<ActionsRow> mutableLiveData2 = new MutableLiveData<>();
        this.mActionsLiveData = mutableLiveData2;
        this.actionsLiveData = mutableLiveData2;
        MutableLiveData<LiveDataResult<Unit>> mutableLiveData3 = new MutableLiveData<>();
        this.mRenameLiveData = mutableLiveData3;
        this.renameLiveData = mutableLiveData3;
        MutableLiveData<LiveDataResult<Unit>> mutableLiveData4 = new MutableLiveData<>();
        this.mDeleteLiveData = mutableLiveData4;
        this.deleteLiveData = mutableLiveData4;
    }

    /* compiled from: PortfolioApplicationDetailViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ActionsRow;", "", "actions", "", "Lcom/moneyfarm/data/enum/PortfolioAction;", "applicationId", "", "applicationName", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getActions", "()Ljava/util/List;", "getApplicationId", "()Ljava/lang/String;", "getApplicationName", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ActionsRow {
        public static final int $stable = 8;
        private final List<PortfolioAction> actions;
        private final String applicationId;
        private final String applicationName;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ActionsRow copy$default(ActionsRow actionsRow, List list, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = actionsRow.actions;
            }
            if ((i & 2) != 0) {
                str = actionsRow.applicationId;
            }
            if ((i & 4) != 0) {
                str2 = actionsRow.applicationName;
            }
            return actionsRow.copy(list, str, str2);
        }

        public final List<PortfolioAction> component1() {
            return this.actions;
        }

        /* renamed from: component2, reason: from getter */
        public final String getApplicationId() {
            return this.applicationId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getApplicationName() {
            return this.applicationName;
        }

        public final ActionsRow copy(List<? extends PortfolioAction> actions, String applicationId, String applicationName) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(applicationName, "applicationName");
            return new ActionsRow(actions, applicationId, applicationName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionsRow)) {
                return false;
            }
            ActionsRow actionsRow = (ActionsRow) other;
            return Intrinsics.areEqual(this.actions, actionsRow.actions) && Intrinsics.areEqual(this.applicationId, actionsRow.applicationId) && Intrinsics.areEqual(this.applicationName, actionsRow.applicationName);
        }

        public int hashCode() {
            return (((this.actions.hashCode() * 31) + this.applicationId.hashCode()) * 31) + this.applicationName.hashCode();
        }

        public String toString() {
            return "ActionsRow(actions=" + this.actions + ", applicationId=" + this.applicationId + ", applicationName=" + this.applicationName + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ActionsRow(List<? extends PortfolioAction> actions, String applicationId, String applicationName) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(applicationName, "applicationName");
            this.actions = actions;
            this.applicationId = applicationId;
            this.applicationName = applicationName;
        }

        public final List<PortfolioAction> getActions() {
            return this.actions;
        }

        public final String getApplicationId() {
            return this.applicationId;
        }

        public final String getApplicationName() {
            return this.applicationName;
        }
    }

    /* compiled from: PortfolioApplicationDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$UiState;", "", "Success", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$UiState$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UiState {

        /* compiled from: PortfolioApplicationDetailViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$UiState$Success;", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$UiState;", "headerIcon", "", "headerTitle", "", "headerSubtitle", "notification", "Lcom/moneyfarm/ui/models/NotificationUiModel;", "cta", "Lcom/moneyfarm/ui/models/UiModelCta;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/NotificationUiModel;Lcom/moneyfarm/ui/models/UiModelCta;)V", "getHeaderIcon", "()I", "getHeaderTitle", "()Ljava/lang/String;", "getHeaderSubtitle", "getNotification", "()Lcom/moneyfarm/ui/models/NotificationUiModel;", "getCta", "()Lcom/moneyfarm/ui/models/UiModelCta;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Success implements UiState {
            public static final int $stable = 8;
            private final UiModelCta cta;
            private final int headerIcon;
            private final String headerSubtitle;
            private final String headerTitle;
            private final NotificationUiModel notification;

            public Success() {
                this(0, null, null, null, null, 31, null);
            }

            public static /* synthetic */ Success copy$default(Success success, int i, String str, String str2, NotificationUiModel notificationUiModel, UiModelCta uiModelCta, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = success.headerIcon;
                }
                if ((i2 & 2) != 0) {
                    str = success.headerTitle;
                }
                if ((i2 & 4) != 0) {
                    str2 = success.headerSubtitle;
                }
                if ((i2 & 8) != 0) {
                    notificationUiModel = success.notification;
                }
                if ((i2 & 16) != 0) {
                    uiModelCta = success.cta;
                }
                UiModelCta uiModelCta2 = uiModelCta;
                String str3 = str2;
                return success.copy(i, str, str3, notificationUiModel, uiModelCta2);
            }

            /* renamed from: component1, reason: from getter */
            public final int getHeaderIcon() {
                return this.headerIcon;
            }

            /* renamed from: component2, reason: from getter */
            public final String getHeaderTitle() {
                return this.headerTitle;
            }

            /* renamed from: component3, reason: from getter */
            public final String getHeaderSubtitle() {
                return this.headerSubtitle;
            }

            /* renamed from: component4, reason: from getter */
            public final NotificationUiModel getNotification() {
                return this.notification;
            }

            /* renamed from: component5, reason: from getter */
            public final UiModelCta getCta() {
                return this.cta;
            }

            public final Success copy(int headerIcon, String headerTitle, String headerSubtitle, NotificationUiModel notification, UiModelCta cta) {
                Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
                Intrinsics.checkNotNullParameter(headerSubtitle, "headerSubtitle");
                return new Success(headerIcon, headerTitle, headerSubtitle, notification, cta);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return this.headerIcon == success.headerIcon && Intrinsics.areEqual(this.headerTitle, success.headerTitle) && Intrinsics.areEqual(this.headerSubtitle, success.headerSubtitle) && Intrinsics.areEqual(this.notification, success.notification) && Intrinsics.areEqual(this.cta, success.cta);
            }

            public int hashCode() {
                int hashCode = ((((Integer.hashCode(this.headerIcon) * 31) + this.headerTitle.hashCode()) * 31) + this.headerSubtitle.hashCode()) * 31;
                NotificationUiModel notificationUiModel = this.notification;
                int hashCode2 = (hashCode + (notificationUiModel == null ? 0 : notificationUiModel.hashCode())) * 31;
                UiModelCta uiModelCta = this.cta;
                return hashCode2 + (uiModelCta != null ? uiModelCta.hashCode() : 0);
            }

            public String toString() {
                return "Success(headerIcon=" + this.headerIcon + ", headerTitle=" + this.headerTitle + ", headerSubtitle=" + this.headerSubtitle + ", notification=" + this.notification + ", cta=" + this.cta + ")";
            }

            public Success(int i, String headerTitle, String headerSubtitle, NotificationUiModel notificationUiModel, UiModelCta uiModelCta) {
                Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
                Intrinsics.checkNotNullParameter(headerSubtitle, "headerSubtitle");
                this.headerIcon = i;
                this.headerTitle = headerTitle;
                this.headerSubtitle = headerSubtitle;
                this.notification = notificationUiModel;
                this.cta = uiModelCta;
            }

            public final int getHeaderIcon() {
                return this.headerIcon;
            }

            /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
                java.lang.NullPointerException
                */
            public /* synthetic */ Success(int r3, java.lang.String r4, java.lang.String r5, com.moneyfarm.ui.models.NotificationUiModel r6, com.moneyfarm.ui.models.UiModelCta r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
                /*
                    r2 = this;
                    r9 = r8 & 1
                    if (r9 == 0) goto L6
                    int r3 = com.moneyfarm.R.drawable.ic_padlock_closed
                L6:
                    r9 = r8 & 2
                    r0 = 0
                    if (r9 == 0) goto L19
                    com.moneyfarm.i18n.MfS$Companion r4 = com.moneyfarm.i18n.MfS.INSTANCE
                    com.moneyfarm.i18n.MfSSmithersKey$Companion r9 = com.moneyfarm.i18n.MfSSmithersKey.INSTANCE
                    java.lang.String r9 = r9.m13033getApplicationDetailEmptyStateTitleJxLJQgU()
                    com.moneyfarm.i18n.MfSParam[] r1 = new com.moneyfarm.i18n.MfSParam[r0]
                    java.lang.String r4 = r4.m12700smithersCeaDx_A(r9, r1)
                L19:
                    r9 = r8 & 4
                    if (r9 == 0) goto L2b
                    com.moneyfarm.i18n.MfS$Companion r5 = com.moneyfarm.i18n.MfS.INSTANCE
                    com.moneyfarm.i18n.MfSSmithersKey$Companion r9 = com.moneyfarm.i18n.MfSSmithersKey.INSTANCE
                    java.lang.String r9 = r9.m13032getApplicationDetailEmptyStateSubtitleJxLJQgU()
                    com.moneyfarm.i18n.MfSParam[] r0 = new com.moneyfarm.i18n.MfSParam[r0]
                    java.lang.String r5 = r5.m12700smithersCeaDx_A(r9, r0)
                L2b:
                    r9 = r8 & 8
                    r0 = 0
                    if (r9 == 0) goto L31
                    r6 = r0
                L31:
                    r8 = r8 & 16
                    if (r8 == 0) goto L3c
                    r9 = r0
                    r7 = r5
                    r8 = r6
                    r5 = r3
                    r6 = r4
                    r4 = r2
                    goto L42
                L3c:
                    r9 = r7
                    r8 = r6
                    r6 = r4
                    r7 = r5
                    r4 = r2
                    r5 = r3
                L42:
                    r4.<init>(r5, r6, r7, r8, r9)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailViewModel.UiState.Success.<init>(int, java.lang.String, java.lang.String, com.moneyfarm.ui.models.NotificationUiModel, com.moneyfarm.ui.models.UiModelCta, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }

            public final String getHeaderTitle() {
                return this.headerTitle;
            }

            public final String getHeaderSubtitle() {
                return this.headerSubtitle;
            }

            public final NotificationUiModel getNotification() {
                return this.notification;
            }

            public final UiModelCta getCta() {
                return this.cta;
            }
        }
    }

    public final LiveData<UiState> getUiStateLiveData() {
        return this.uiStateLiveData;
    }

    public final LiveData<ActionsRow> getActionsLiveData() {
        return this.actionsLiveData;
    }

    public final LiveData<LiveDataResult<Unit>> getRenameLiveData() {
        return this.renameLiveData;
    }

    public final LiveData<LiveDataResult<Unit>> getDeleteLiveData() {
        return this.deleteLiveData;
    }

    public final void setupApplication() {
        this.mUiStateLiveData.postValue(new UiState.Success(0, null, null, null, new UiModelCta(ButtonSimple.Style.Primary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13031getApplicationDetailCtaJxLJQgU(), new MfSParam[0]), ApplicationDetailAction.ContinuePortfolioCreation.INSTANCE), 7, null));
        setupOverflowMenu();
    }

    private final void setupOverflowMenu() {
        LifeInsuranceEntity.Status status;
        MutableLiveData<ActionsRow> mutableLiveData = this.mActionsLiveData;
        PortfolioAction[] portfolioActionArr = new PortfolioAction[2];
        portfolioActionArr[0] = PortfolioAction.Rename;
        portfolioActionArr[1] = (this.product != ProductEntity.LifeInsuranceDiscretionary || (status = this.lifeInsuranceStatus) == null || status.isCancellable()) ? PortfolioAction.Delete : null;
        mutableLiveData.postValue(new ActionsRow(CollectionsKt.listOfNotNull((Object[]) portfolioActionArr), this.applicationId, this.applicationName));
    }

    public final void onAction(UiModelCta.Action action) {
        AppRoute.RouteToLifeInsurancePortfolioApplication routeToLifeInsurancePortfolioApplication;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof ApplicationDetailAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        ApplicationDetailAction applicationDetailAction = (ApplicationDetailAction) action;
        if (applicationDetailAction instanceof ApplicationDetailAction.ContinuePortfolioCreation) {
            LiveEvent<AppRoute.RouteTo> mAppRouterNavigationLiveEvent = getMAppRouterNavigationLiveEvent();
            int i = WhenMappings.$EnumSwitchMapping$0[this.product.ordinal()];
            if (i == 1) {
                routeToLifeInsurancePortfolioApplication = new AppRoute.RouteToLifeInsurancePortfolioApplication(this.applicationId);
            } else if (i == 2 || i == 3) {
                routeToLifeInsurancePortfolioApplication = new AppRoute.RouteToCreateSipp("?applicationId=" + this.applicationId);
            } else {
                routeToLifeInsurancePortfolioApplication = new AppRoute.RouteToOnBoardingCallback("?applicationId=" + this.applicationId);
            }
            mAppRouterNavigationLiveEvent.postValue(routeToLifeInsurancePortfolioApplication);
            Unit unit = Unit.INSTANCE;
            return;
        }
        if (applicationDetailAction instanceof ApplicationDetailAction.Delete) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioApplicationDetailViewModel$onAction$1(this, null), 3, null);
        } else {
            if (applicationDetailAction instanceof ApplicationDetailAction.Rename) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioApplicationDetailViewModel$onAction$2(this, action, null), 3, null);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* compiled from: PortfolioApplicationDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "ContinuePortfolioCreation", "Delete", "Rename", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction$ContinuePortfolioCreation;", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction$Delete;", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction$Rename;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ApplicationDetailAction extends UiModelCta.Action {

        /* compiled from: PortfolioApplicationDetailViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction$ContinuePortfolioCreation;", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ContinuePortfolioCreation implements ApplicationDetailAction {
            public static final int $stable = 0;
            public static final ContinuePortfolioCreation INSTANCE = new ContinuePortfolioCreation();
            public static final Parcelable.Creator<ContinuePortfolioCreation> CREATOR = new Creator();

            /* compiled from: PortfolioApplicationDetailViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<ContinuePortfolioCreation> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ContinuePortfolioCreation createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return ContinuePortfolioCreation.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ContinuePortfolioCreation[] newArray(int i) {
                    return new ContinuePortfolioCreation[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ContinuePortfolioCreation)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -178572091;
            }

            public String toString() {
                return "ContinuePortfolioCreation";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private ContinuePortfolioCreation() {
            }
        }

        /* compiled from: PortfolioApplicationDetailViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction$Delete;", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Delete implements ApplicationDetailAction {
            public static final int $stable = 0;
            public static final Delete INSTANCE = new Delete();
            public static final Parcelable.Creator<Delete> CREATOR = new Creator();

            /* compiled from: PortfolioApplicationDetailViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<Delete> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Delete createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Delete.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Delete[] newArray(int i) {
                    return new Delete[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Delete)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1017221274;
            }

            public String toString() {
                return "Delete";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private Delete() {
            }
        }

        /* compiled from: PortfolioApplicationDetailViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction$Rename;", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel$ApplicationDetailAction;", "newName", "", "<init>", "(Ljava/lang/String;)V", "getNewName", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Rename implements ApplicationDetailAction {
            public static final int $stable = 0;
            public static final Parcelable.Creator<Rename> CREATOR = new Creator();
            private final String newName;

            /* compiled from: PortfolioApplicationDetailViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<Rename> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Rename createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Rename(parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Rename[] newArray(int i) {
                    return new Rename[i];
                }
            }

            public static /* synthetic */ Rename copy$default(Rename rename, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = rename.newName;
                }
                return rename.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getNewName() {
                return this.newName;
            }

            public final Rename copy(String newName) {
                Intrinsics.checkNotNullParameter(newName, "newName");
                return new Rename(newName);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Rename) && Intrinsics.areEqual(this.newName, ((Rename) other).newName);
            }

            public int hashCode() {
                return this.newName.hashCode();
            }

            public String toString() {
                return "Rename(newName=" + this.newName + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.newName);
            }

            public Rename(String newName) {
                Intrinsics.checkNotNullParameter(newName, "newName");
                this.newName = newName;
            }

            public final String getNewName() {
                return this.newName;
            }
        }
    }
}
