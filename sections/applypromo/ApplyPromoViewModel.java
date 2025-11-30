package com.moneyfarm.sections.applypromo;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.repository.PromotionsRepository;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.ui.models.UiModelCta;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ApplyPromoViewModel.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel;", "Lcom/moneyfarm/MfViewModel;", "arguments", "Landroid/os/Bundle;", "promotionsRepository", "Lcom/moneyfarm/domain/repository/PromotionsRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/domain/repository/PromotionsRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "promoCode", "", "_applyPromoFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$UiState;", "applyPromoFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getApplyPromoFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "applyPromoCode", "", "onAction", "context", "Landroid/content/Context;", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "UiState", "ApplyPromoAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ApplyPromoViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<UiState> _applyPromoFlow;
    private final String promoCode;
    private final PromotionsRepository promotionsRepository;
    private final Trackers trackers;

    public ApplyPromoViewModel(Bundle bundle, PromotionsRepository promotionsRepository, Trackers trackers) {
        String string;
        Intrinsics.checkNotNullParameter(promotionsRepository, "promotionsRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.promotionsRepository = promotionsRepository;
        this.trackers = trackers;
        if (bundle == null || (string = bundle.getString("code")) == null) {
            throw new IllegalArgumentException("ApplyPromo.CODE argument cannot be null");
        }
        this.promoCode = string;
        this._applyPromoFlow = StateFlowKt.MutableStateFlow(null);
    }

    /* compiled from: ApplyPromoViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$UiState;", "", "Loading", "Result", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$UiState$Loading;", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$UiState$Result;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UiState {

        /* compiled from: ApplyPromoViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$UiState$Loading;", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$UiState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements UiState {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -936419026;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: ApplyPromoViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$UiState$Result;", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$UiState;", "animationRes", "", "title", "", "description", "primaryCta", "Lcom/moneyfarm/ui/models/UiModelCta;", "secondaryCta", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/UiModelCta;Lcom/moneyfarm/ui/models/UiModelCta;)V", "getAnimationRes", "()I", "getTitle", "()Ljava/lang/String;", "getDescription", "getPrimaryCta", "()Lcom/moneyfarm/ui/models/UiModelCta;", "getSecondaryCta", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Result implements UiState {
            public static final int $stable = 0;
            private final int animationRes;
            private final String description;
            private final UiModelCta primaryCta;
            private final UiModelCta secondaryCta;
            private final String title;

            public static /* synthetic */ Result copy$default(Result result, int i, String str, String str2, UiModelCta uiModelCta, UiModelCta uiModelCta2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = result.animationRes;
                }
                if ((i2 & 2) != 0) {
                    str = result.title;
                }
                if ((i2 & 4) != 0) {
                    str2 = result.description;
                }
                if ((i2 & 8) != 0) {
                    uiModelCta = result.primaryCta;
                }
                if ((i2 & 16) != 0) {
                    uiModelCta2 = result.secondaryCta;
                }
                UiModelCta uiModelCta3 = uiModelCta2;
                String str3 = str2;
                return result.copy(i, str, str3, uiModelCta, uiModelCta3);
            }

            /* renamed from: component1, reason: from getter */
            public final int getAnimationRes() {
                return this.animationRes;
            }

            /* renamed from: component2, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component3, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* renamed from: component4, reason: from getter */
            public final UiModelCta getPrimaryCta() {
                return this.primaryCta;
            }

            /* renamed from: component5, reason: from getter */
            public final UiModelCta getSecondaryCta() {
                return this.secondaryCta;
            }

            public final Result copy(int animationRes, String title, String description, UiModelCta primaryCta, UiModelCta secondaryCta) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(primaryCta, "primaryCta");
                return new Result(animationRes, title, description, primaryCta, secondaryCta);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Result)) {
                    return false;
                }
                Result result = (Result) other;
                return this.animationRes == result.animationRes && Intrinsics.areEqual(this.title, result.title) && Intrinsics.areEqual(this.description, result.description) && Intrinsics.areEqual(this.primaryCta, result.primaryCta) && Intrinsics.areEqual(this.secondaryCta, result.secondaryCta);
            }

            public int hashCode() {
                int hashCode = ((((((Integer.hashCode(this.animationRes) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.primaryCta.hashCode()) * 31;
                UiModelCta uiModelCta = this.secondaryCta;
                return hashCode + (uiModelCta == null ? 0 : uiModelCta.hashCode());
            }

            public String toString() {
                return "Result(animationRes=" + this.animationRes + ", title=" + this.title + ", description=" + this.description + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ")";
            }

            public Result(int i, String title, String description, UiModelCta primaryCta, UiModelCta uiModelCta) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(primaryCta, "primaryCta");
                this.animationRes = i;
                this.title = title;
                this.description = description;
                this.primaryCta = primaryCta;
                this.secondaryCta = uiModelCta;
            }

            public final int getAnimationRes() {
                return this.animationRes;
            }

            public final String getDescription() {
                return this.description;
            }

            public final UiModelCta getPrimaryCta() {
                return this.primaryCta;
            }

            public final UiModelCta getSecondaryCta() {
                return this.secondaryCta;
            }

            public final String getTitle() {
                return this.title;
            }
        }
    }

    public final StateFlow<UiState> getApplyPromoFlow() {
        return this._applyPromoFlow;
    }

    public final void applyPromoCode() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ApplyPromoViewModel$applyPromoCode$1(this, null), 3, null);
    }

    public final void onAction(Context context, UiModelCta.Action action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof ApplyPromoAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        ApplyPromoAction applyPromoAction = (ApplyPromoAction) action;
        if (applyPromoAction instanceof ApplyPromoAction.Close) {
            FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
            if (parentFragmentActivity != null) {
                parentFragmentActivity.finish();
                return;
            }
            return;
        }
        if (!(applyPromoAction instanceof ApplyPromoAction.ContactUs)) {
            throw new NoWhenBranchMatchedException();
        }
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.ApplyPromo, null, AppRoute.ModalRouteContactUs.CALL_REASON_CLAIM_PROMO_FAILURE, false, 10, null));
    }

    /* compiled from: ApplyPromoViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$ApplyPromoAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "Close", "ContactUs", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$ApplyPromoAction$Close;", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$ApplyPromoAction$ContactUs;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ApplyPromoAction extends UiModelCta.Action {

        /* compiled from: ApplyPromoViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$ApplyPromoAction$Close;", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$ApplyPromoAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Close implements ApplyPromoAction {
            public static final int $stable = 0;
            public static final Close INSTANCE = new Close();
            public static final Parcelable.Creator<Close> CREATOR = new Creator();

            /* compiled from: ApplyPromoViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<Close> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Close createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Close.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Close[] newArray(int i) {
                    return new Close[i];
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
                if (!(other instanceof Close)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -357159682;
            }

            public String toString() {
                return "Close";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private Close() {
            }
        }

        /* compiled from: ApplyPromoViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$ApplyPromoAction$ContactUs;", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel$ApplyPromoAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ContactUs implements ApplyPromoAction {
            public static final int $stable = 0;
            public static final ContactUs INSTANCE = new ContactUs();
            public static final Parcelable.Creator<ContactUs> CREATOR = new Creator();

            /* compiled from: ApplyPromoViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<ContactUs> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ContactUs createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return ContactUs.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ContactUs[] newArray(int i) {
                    return new ContactUs[i];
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
                if (!(other instanceof ContactUs)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 505676516;
            }

            public String toString() {
                return "ContactUs";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private ContactUs() {
            }
        }
    }
}
