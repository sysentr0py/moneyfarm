package com.moneyfarm.sections.account.advicecentre;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.advicecentre.models.AbsRow;
import com.moneyfarm.ui.models.UiModelCta;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: AdviceCentreViewModel.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0015\u001a\u00020\u0016J\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fH\u0002J\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreViewModel;", "Lcom/moneyfarm/MfViewModel;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "mAdviceCentreRowsLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/account/advicecentre/models/AbsRow;", "adviceCentreRowsLiveData", "Landroidx/lifecycle/LiveData;", "getAdviceCentreRowsLiveData", "()Landroidx/lifecycle/LiveData;", "loadRows", "", "setAdviceCentreRows", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "requiredActions", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity;", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "AdviceCentreAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AdviceCentreViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final AppRouter appRouter;
    private final MutableLiveData<LiveDataResult<List<AbsRow>>> mAdviceCentreRowsLiveData;
    private final PreferencesManager preferencesManager;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    public AdviceCentreViewModel(PreferencesManager preferencesManager, UserDataSource userDataSource, AppRouter appRouter, Trackers trackers) {
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.preferencesManager = preferencesManager;
        this.userDataSource = userDataSource;
        this.appRouter = appRouter;
        this.trackers = trackers;
        this.mAdviceCentreRowsLiveData = new MutableLiveData<>();
    }

    public final LiveData<LiveDataResult<List<AbsRow>>> getAdviceCentreRowsLiveData() {
        return this.mAdviceCentreRowsLiveData;
    }

    public final void loadRows() {
        this.mAdviceCentreRowsLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AdviceCentreViewModel$loadRows$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAdviceCentreRows(UserEntity user, List<RequiredActionEntity> requiredActions) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AdviceCentreViewModel$setAdviceCentreRows$1(requiredActions, this, user, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onAction(UiModelCta.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof AdviceCentreAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(((AdviceCentreAction) action) instanceof AdviceCentreAction.NavigateToPersonalDetailsUpdate)) {
            throw new NoWhenBranchMatchedException();
        }
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToPersonalDetailsUpdate(null, 1, 0 == true ? 1 : 0));
    }

    /* compiled from: AdviceCentreViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreViewModel$AdviceCentreAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "NavigateToPersonalDetailsUpdate", "Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreViewModel$AdviceCentreAction$NavigateToPersonalDetailsUpdate;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface AdviceCentreAction extends UiModelCta.Action {

        /* compiled from: AdviceCentreViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreViewModel$AdviceCentreAction$NavigateToPersonalDetailsUpdate;", "Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreViewModel$AdviceCentreAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToPersonalDetailsUpdate implements AdviceCentreAction {
            public static final int $stable = 0;
            public static final NavigateToPersonalDetailsUpdate INSTANCE = new NavigateToPersonalDetailsUpdate();
            public static final Parcelable.Creator<NavigateToPersonalDetailsUpdate> CREATOR = new Creator();

            /* compiled from: AdviceCentreViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToPersonalDetailsUpdate> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToPersonalDetailsUpdate createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return NavigateToPersonalDetailsUpdate.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToPersonalDetailsUpdate[] newArray(int i) {
                    return new NavigateToPersonalDetailsUpdate[i];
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
                if (!(other instanceof NavigateToPersonalDetailsUpdate)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1347380758;
            }

            public String toString() {
                return "NavigateToPersonalDetailsUpdate";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private NavigateToPersonalDetailsUpdate() {
            }
        }
    }
}
