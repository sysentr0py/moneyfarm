package com.moneyfarm.sections.instrument;

import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction;", "", "None", "Navigate", "LaunchActivity", "ShowFragment", "NavigateCompose", "ShowFeesBottomSheet", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$LaunchActivity;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$Navigate;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$NavigateCompose;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$None;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$ShowFeesBottomSheet;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$ShowFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface InstrumentDetailScreenAction {

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$None;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class None implements InstrumentDetailScreenAction {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof None)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -855257152;
        }

        public String toString() {
            return "None";
        }

        private None() {
        }
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$Navigate;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction;", "route", "Lcom/moneyfarm/router/AppRoute;", "<init>", "(Lcom/moneyfarm/router/AppRoute;)V", "getRoute", "()Lcom/moneyfarm/router/AppRoute;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Navigate implements InstrumentDetailScreenAction {
        public static final int $stable = 8;
        private final AppRoute route;

        public static /* synthetic */ Navigate copy$default(Navigate navigate, AppRoute appRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                appRoute = navigate.route;
            }
            return navigate.copy(appRoute);
        }

        /* renamed from: component1, reason: from getter */
        public final AppRoute getRoute() {
            return this.route;
        }

        public final Navigate copy(AppRoute route) {
            Intrinsics.checkNotNullParameter(route, "route");
            return new Navigate(route);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Navigate) && Intrinsics.areEqual(this.route, ((Navigate) other).route);
        }

        public int hashCode() {
            return this.route.hashCode();
        }

        public String toString() {
            return "Navigate(route=" + this.route + ")";
        }

        public Navigate(AppRoute route) {
            Intrinsics.checkNotNullParameter(route, "route");
            this.route = route;
        }

        public final AppRoute getRoute() {
            return this.route;
        }
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$LaunchActivity;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction;", "intent", "Landroid/content/Intent;", "<init>", "(Landroid/content/Intent;)V", "getIntent", "()Landroid/content/Intent;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class LaunchActivity implements InstrumentDetailScreenAction {
        public static final int $stable = 8;
        private final Intent intent;

        public static /* synthetic */ LaunchActivity copy$default(LaunchActivity launchActivity, Intent intent, int i, Object obj) {
            if ((i & 1) != 0) {
                intent = launchActivity.intent;
            }
            return launchActivity.copy(intent);
        }

        /* renamed from: component1, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        public final LaunchActivity copy(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return new LaunchActivity(intent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchActivity) && Intrinsics.areEqual(this.intent, ((LaunchActivity) other).intent);
        }

        public int hashCode() {
            return this.intent.hashCode();
        }

        public String toString() {
            return "LaunchActivity(intent=" + this.intent + ")";
        }

        public LaunchActivity(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            this.intent = intent;
        }

        public final Intent getIntent() {
            return this.intent;
        }
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$ShowFragment;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction;", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "(Lcom/moneyfarm/ds/components/MfBottomSheetFragment;)V", "getFragment", "()Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ShowFragment implements InstrumentDetailScreenAction {
        public static final int $stable = MfBottomSheetFragment.$stable;
        private final MfBottomSheetFragment fragment;

        public static /* synthetic */ ShowFragment copy$default(ShowFragment showFragment, MfBottomSheetFragment mfBottomSheetFragment, int i, Object obj) {
            if ((i & 1) != 0) {
                mfBottomSheetFragment = showFragment.fragment;
            }
            return showFragment.copy(mfBottomSheetFragment);
        }

        /* renamed from: component1, reason: from getter */
        public final MfBottomSheetFragment getFragment() {
            return this.fragment;
        }

        public final ShowFragment copy(MfBottomSheetFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return new ShowFragment(fragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowFragment) && Intrinsics.areEqual(this.fragment, ((ShowFragment) other).fragment);
        }

        public int hashCode() {
            return this.fragment.hashCode();
        }

        public String toString() {
            return "ShowFragment(fragment=" + this.fragment + ")";
        }

        public ShowFragment(MfBottomSheetFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.fragment = fragment;
        }

        public final MfBottomSheetFragment getFragment() {
            return this.fragment;
        }
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$NavigateCompose;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction;", "route", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute;", "<init>", "(Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute;)V", "getRoute", "()Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NavigateCompose implements InstrumentDetailScreenAction {
        public static final int $stable = 8;
        private final InstrumentDetailRoute route;

        public static /* synthetic */ NavigateCompose copy$default(NavigateCompose navigateCompose, InstrumentDetailRoute instrumentDetailRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                instrumentDetailRoute = navigateCompose.route;
            }
            return navigateCompose.copy(instrumentDetailRoute);
        }

        /* renamed from: component1, reason: from getter */
        public final InstrumentDetailRoute getRoute() {
            return this.route;
        }

        public final NavigateCompose copy(InstrumentDetailRoute route) {
            Intrinsics.checkNotNullParameter(route, "route");
            return new NavigateCompose(route);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateCompose) && Intrinsics.areEqual(this.route, ((NavigateCompose) other).route);
        }

        public int hashCode() {
            return this.route.hashCode();
        }

        public String toString() {
            return "NavigateCompose(route=" + this.route + ")";
        }

        public NavigateCompose(InstrumentDetailRoute route) {
            Intrinsics.checkNotNullParameter(route, "route");
            this.route = route;
        }

        public final InstrumentDetailRoute getRoute() {
            return this.route;
        }
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction$ShowFeesBottomSheet;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction;", "data", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "<init>", "(Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;)V", "getData", "()Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ShowFeesBottomSheet implements InstrumentDetailScreenAction {
        public static final int $stable = 8;
        private final FeesTableBottomSheet.BottomSheetData data;

        public static /* synthetic */ ShowFeesBottomSheet copy$default(ShowFeesBottomSheet showFeesBottomSheet, FeesTableBottomSheet.BottomSheetData bottomSheetData, int i, Object obj) {
            if ((i & 1) != 0) {
                bottomSheetData = showFeesBottomSheet.data;
            }
            return showFeesBottomSheet.copy(bottomSheetData);
        }

        /* renamed from: component1, reason: from getter */
        public final FeesTableBottomSheet.BottomSheetData getData() {
            return this.data;
        }

        public final ShowFeesBottomSheet copy(FeesTableBottomSheet.BottomSheetData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new ShowFeesBottomSheet(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowFeesBottomSheet) && Intrinsics.areEqual(this.data, ((ShowFeesBottomSheet) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "ShowFeesBottomSheet(data=" + this.data + ")";
        }

        public ShowFeesBottomSheet(FeesTableBottomSheet.BottomSheetData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public final FeesTableBottomSheet.BottomSheetData getData() {
            return this.data;
        }
    }
}
