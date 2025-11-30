package com.moneyfarm;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.common.ComposeBottomSheetCollector;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: MfViewModel.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001:\u00056789:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0013H\u0004J\u0010\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0018H\u0004J\b\u0010'\u001a\u00020#H\u0004JZ\u0010\"\u001a\u00020#2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\b\b\u0003\u0010+\u001a\u00020,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\b\b\u0002\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0004R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\bR\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n8F¢\u0006\u0006\u001a\u0004\b!\u0010\f¨\u0006;"}, d2 = {"Lcom/moneyfarm/MfViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "mAppRouterNavigationLiveEvent", "Lcom/hadilq/liveevent/LiveEvent;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "getMAppRouterNavigationLiveEvent", "()Lcom/hadilq/liveevent/LiveEvent;", "appRouterNavigationLiveEvent", "Landroidx/lifecycle/LiveData;", "getAppRouterNavigationLiveEvent", "()Landroidx/lifecycle/LiveData;", "mActivityEventLiveEvent", "Lcom/moneyfarm/MfViewModel$ActivityEvent;", "getMActivityEventLiveEvent", "activityEventLiveEvent", "getActivityEventLiveEvent", "mShowBottomSheetLiveEvent", "Lcom/moneyfarm/MfViewModel$BottomSheetUI;", "showBottomSheetLiveEvent", "getShowBottomSheetLiveEvent", "showComposeBottomSheetChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;", "showComposeBottomSheetFlow", "Lkotlinx/coroutines/flow/Flow;", "getShowComposeBottomSheetFlow", "()Lkotlinx/coroutines/flow/Flow;", "mShowBottomSheetWithOptionsLiveEvent", "Lcom/moneyfarm/MfViewModel$SelectionDetailedBottomSheetUI;", "getMShowBottomSheetWithOptionsLiveEvent", "showBottomSheetWithOptionsLiveEvent", "getShowBottomSheetWithOptionsLiveEvent", "showBottomSheet", "", "bottomSheet", "showComposeBottomSheet", "composeBottomSheet", "hideComposeBottomSheet", "title", "", "markdown", "icon", "", "uniconsIcon", "Lcom/moneyfarm/ds/IconInterface;", "style", "Lcom/moneyfarm/ui/BottomSheetContent$Style;", "type", "Lcom/moneyfarm/MfViewModel$BottomSheetUI$Type;", "positiveCta", "Lcom/moneyfarm/MfViewModel$BottomSheetCtaUI;", "negativeCta", "ActivityEvent", "BottomSheetUI", "SelectionDetailedBottomSheetUI", "ButtonCtaUI", "BottomSheetCtaUI", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public abstract class MfViewModel extends ViewModel {
    public static final int $stable = 8;
    private final LiveEvent<SelectionDetailedBottomSheetUI> mShowBottomSheetWithOptionsLiveEvent;
    private final Channel<ComposeBottomSheetCollector.UIContent> showComposeBottomSheetChannel;
    private final Flow<ComposeBottomSheetCollector.UIContent> showComposeBottomSheetFlow;
    private final LiveEvent<AppRoute.RouteTo> mAppRouterNavigationLiveEvent = new LiveEvent<>();
    private final LiveEvent<ActivityEvent> mActivityEventLiveEvent = new LiveEvent<>();
    private final LiveEvent<BottomSheetUI> mShowBottomSheetLiveEvent = new LiveEvent<>();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomSheet$lambda$0(View view) {
    }

    public MfViewModel() {
        Channel<ComposeBottomSheetCollector.UIContent> Channel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        this.showComposeBottomSheetChannel = Channel$default;
        this.showComposeBottomSheetFlow = FlowKt.receiveAsFlow(Channel$default);
        this.mShowBottomSheetWithOptionsLiveEvent = new LiveEvent<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final LiveEvent<AppRoute.RouteTo> getMAppRouterNavigationLiveEvent() {
        return this.mAppRouterNavigationLiveEvent;
    }

    public final LiveData<AppRoute.RouteTo> getAppRouterNavigationLiveEvent() {
        return this.mAppRouterNavigationLiveEvent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final LiveEvent<ActivityEvent> getMActivityEventLiveEvent() {
        return this.mActivityEventLiveEvent;
    }

    public final LiveData<ActivityEvent> getActivityEventLiveEvent() {
        return this.mActivityEventLiveEvent;
    }

    public final LiveData<BottomSheetUI> getShowBottomSheetLiveEvent() {
        return this.mShowBottomSheetLiveEvent;
    }

    public final Flow<ComposeBottomSheetCollector.UIContent> getShowComposeBottomSheetFlow() {
        return this.showComposeBottomSheetFlow;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final LiveEvent<SelectionDetailedBottomSheetUI> getMShowBottomSheetWithOptionsLiveEvent() {
        return this.mShowBottomSheetWithOptionsLiveEvent;
    }

    public final LiveData<SelectionDetailedBottomSheetUI> getShowBottomSheetWithOptionsLiveEvent() {
        return this.mShowBottomSheetWithOptionsLiveEvent;
    }

    /* compiled from: MfViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/MfViewModel$ActivityEvent;", "", "FinishActivity", "Lcom/moneyfarm/MfViewModel$ActivityEvent$FinishActivity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
    public interface ActivityEvent {

        /* compiled from: MfViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/MfViewModel$ActivityEvent$FinishActivity;", "Lcom/moneyfarm/MfViewModel$ActivityEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes7.dex */
        public static final /* data */ class FinishActivity implements ActivityEvent {
            public static final int $stable = 0;
            public static final FinishActivity INSTANCE = new FinishActivity();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FinishActivity)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1902233267;
            }

            public String toString() {
                return "FinishActivity";
            }

            private FinishActivity() {
            }
        }
    }

    /* compiled from: MfViewModel.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001.BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010'\u001a\u00020\u000fHÆ\u0003J_\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\tHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/moneyfarm/MfViewModel$BottomSheetUI;", "", "title", "", "markdown", "positiveCta", "Lcom/moneyfarm/MfViewModel$BottomSheetCtaUI;", "negativeCta", "icon", "", "uniconsIcon", "Lcom/moneyfarm/ds/IconInterface;", "style", "Lcom/moneyfarm/ui/BottomSheetContent$Style;", "type", "Lcom/moneyfarm/MfViewModel$BottomSheetUI$Type;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/MfViewModel$BottomSheetCtaUI;Lcom/moneyfarm/MfViewModel$BottomSheetCtaUI;ILcom/moneyfarm/ds/IconInterface;Lcom/moneyfarm/ui/BottomSheetContent$Style;Lcom/moneyfarm/MfViewModel$BottomSheetUI$Type;)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "getPositiveCta", "()Lcom/moneyfarm/MfViewModel$BottomSheetCtaUI;", "getNegativeCta", "getIcon", "()I", "getUniconsIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getStyle", "()Lcom/moneyfarm/ui/BottomSheetContent$Style;", "getType", "()Lcom/moneyfarm/MfViewModel$BottomSheetUI$Type;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
    public static final /* data */ class BottomSheetUI {
        public static final int $stable = 8;
        private final int icon;
        private final String markdown;
        private final BottomSheetCtaUI negativeCta;
        private final BottomSheetCtaUI positiveCta;
        private final BottomSheetContent.Style style;
        private final String title;
        private final Type type;
        private final IconInterface uniconsIcon;

        public static /* synthetic */ BottomSheetUI copy$default(BottomSheetUI bottomSheetUI, String str, String str2, BottomSheetCtaUI bottomSheetCtaUI, BottomSheetCtaUI bottomSheetCtaUI2, int i, IconInterface iconInterface, BottomSheetContent.Style style, Type type, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = bottomSheetUI.title;
            }
            if ((i2 & 2) != 0) {
                str2 = bottomSheetUI.markdown;
            }
            if ((i2 & 4) != 0) {
                bottomSheetCtaUI = bottomSheetUI.positiveCta;
            }
            if ((i2 & 8) != 0) {
                bottomSheetCtaUI2 = bottomSheetUI.negativeCta;
            }
            if ((i2 & 16) != 0) {
                i = bottomSheetUI.icon;
            }
            if ((i2 & 32) != 0) {
                iconInterface = bottomSheetUI.uniconsIcon;
            }
            if ((i2 & 64) != 0) {
                style = bottomSheetUI.style;
            }
            if ((i2 & 128) != 0) {
                type = bottomSheetUI.type;
            }
            BottomSheetContent.Style style2 = style;
            Type type2 = type;
            int i3 = i;
            IconInterface iconInterface2 = iconInterface;
            return bottomSheetUI.copy(str, str2, bottomSheetCtaUI, bottomSheetCtaUI2, i3, iconInterface2, style2, type2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMarkdown() {
            return this.markdown;
        }

        /* renamed from: component3, reason: from getter */
        public final BottomSheetCtaUI getPositiveCta() {
            return this.positiveCta;
        }

        /* renamed from: component4, reason: from getter */
        public final BottomSheetCtaUI getNegativeCta() {
            return this.negativeCta;
        }

        /* renamed from: component5, reason: from getter */
        public final int getIcon() {
            return this.icon;
        }

        /* renamed from: component6, reason: from getter */
        public final IconInterface getUniconsIcon() {
            return this.uniconsIcon;
        }

        /* renamed from: component7, reason: from getter */
        public final BottomSheetContent.Style getStyle() {
            return this.style;
        }

        /* renamed from: component8, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        public final BottomSheetUI copy(String title, String markdown, BottomSheetCtaUI positiveCta, BottomSheetCtaUI negativeCta, int icon, IconInterface uniconsIcon, BottomSheetContent.Style style, Type type) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(positiveCta, "positiveCta");
            Intrinsics.checkNotNullParameter(type, "type");
            return new BottomSheetUI(title, markdown, positiveCta, negativeCta, icon, uniconsIcon, style, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BottomSheetUI)) {
                return false;
            }
            BottomSheetUI bottomSheetUI = (BottomSheetUI) other;
            return Intrinsics.areEqual(this.title, bottomSheetUI.title) && Intrinsics.areEqual(this.markdown, bottomSheetUI.markdown) && Intrinsics.areEqual(this.positiveCta, bottomSheetUI.positiveCta) && Intrinsics.areEqual(this.negativeCta, bottomSheetUI.negativeCta) && this.icon == bottomSheetUI.icon && Intrinsics.areEqual(this.uniconsIcon, bottomSheetUI.uniconsIcon) && this.style == bottomSheetUI.style && this.type == bottomSheetUI.type;
        }

        public int hashCode() {
            int hashCode = ((((this.title.hashCode() * 31) + this.markdown.hashCode()) * 31) + this.positiveCta.hashCode()) * 31;
            BottomSheetCtaUI bottomSheetCtaUI = this.negativeCta;
            int hashCode2 = (((hashCode + (bottomSheetCtaUI == null ? 0 : bottomSheetCtaUI.hashCode())) * 31) + Integer.hashCode(this.icon)) * 31;
            IconInterface iconInterface = this.uniconsIcon;
            int hashCode3 = (hashCode2 + (iconInterface == null ? 0 : iconInterface.hashCode())) * 31;
            BottomSheetContent.Style style = this.style;
            return ((hashCode3 + (style != null ? style.hashCode() : 0)) * 31) + this.type.hashCode();
        }

        public String toString() {
            return "BottomSheetUI(title=" + this.title + ", markdown=" + this.markdown + ", positiveCta=" + this.positiveCta + ", negativeCta=" + this.negativeCta + ", icon=" + this.icon + ", uniconsIcon=" + this.uniconsIcon + ", style=" + this.style + ", type=" + this.type + ")";
        }

        public BottomSheetUI(String title, String markdown, BottomSheetCtaUI positiveCta, BottomSheetCtaUI bottomSheetCtaUI, int i, IconInterface iconInterface, BottomSheetContent.Style style, Type type) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(positiveCta, "positiveCta");
            Intrinsics.checkNotNullParameter(type, "type");
            this.title = title;
            this.markdown = markdown;
            this.positiveCta = positiveCta;
            this.negativeCta = bottomSheetCtaUI;
            this.icon = i;
            this.uniconsIcon = iconInterface;
            this.style = style;
            this.type = type;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getMarkdown() {
            return this.markdown;
        }

        public final BottomSheetCtaUI getPositiveCta() {
            return this.positiveCta;
        }

        public final BottomSheetCtaUI getNegativeCta() {
            return this.negativeCta;
        }

        public final int getIcon() {
            return this.icon;
        }

        public final IconInterface getUniconsIcon() {
            return this.uniconsIcon;
        }

        public final BottomSheetContent.Style getStyle() {
            return this.style;
        }

        public /* synthetic */ BottomSheetUI(String str, String str2, BottomSheetCtaUI bottomSheetCtaUI, BottomSheetCtaUI bottomSheetCtaUI2, int i, IconInterface iconInterface, BottomSheetContent.Style style, Type type, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, bottomSheetCtaUI, (i2 & 8) != 0 ? null : bottomSheetCtaUI2, i, (i2 & 32) != 0 ? null : iconInterface, (i2 & 64) != 0 ? null : style, (i2 & 128) != 0 ? Type.Normal : type);
        }

        public final Type getType() {
            return this.type;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: MfViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/MfViewModel$BottomSheetUI$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Normal", "FullScreen", "WrapContent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes7.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type Normal = new Type("Normal", 0);
            public static final Type FullScreen = new Type("FullScreen", 1);
            public static final Type WrapContent = new Type("WrapContent", 2);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{Normal, FullScreen, WrapContent};
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Type(String str, int i) {
            }
        }
    }

    /* compiled from: MfViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/MfViewModel$SelectionDetailedBottomSheetUI;", "", "title", "", "selectionDetailedItems", "", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getSelectionDetailedItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
    public static final /* data */ class SelectionDetailedBottomSheetUI {
        public static final int $stable = 8;
        private final List<FormCellSelectionDetailed> selectionDetailedItems;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SelectionDetailedBottomSheetUI copy$default(SelectionDetailedBottomSheetUI selectionDetailedBottomSheetUI, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = selectionDetailedBottomSheetUI.title;
            }
            if ((i & 2) != 0) {
                list = selectionDetailedBottomSheetUI.selectionDetailedItems;
            }
            return selectionDetailedBottomSheetUI.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<FormCellSelectionDetailed> component2() {
            return this.selectionDetailedItems;
        }

        public final SelectionDetailedBottomSheetUI copy(String title, List<? extends FormCellSelectionDetailed> selectionDetailedItems) {
            Intrinsics.checkNotNullParameter(selectionDetailedItems, "selectionDetailedItems");
            return new SelectionDetailedBottomSheetUI(title, selectionDetailedItems);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectionDetailedBottomSheetUI)) {
                return false;
            }
            SelectionDetailedBottomSheetUI selectionDetailedBottomSheetUI = (SelectionDetailedBottomSheetUI) other;
            return Intrinsics.areEqual(this.title, selectionDetailedBottomSheetUI.title) && Intrinsics.areEqual(this.selectionDetailedItems, selectionDetailedBottomSheetUI.selectionDetailedItems);
        }

        public int hashCode() {
            String str = this.title;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.selectionDetailedItems.hashCode();
        }

        public String toString() {
            return "SelectionDetailedBottomSheetUI(title=" + this.title + ", selectionDetailedItems=" + this.selectionDetailedItems + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SelectionDetailedBottomSheetUI(String str, List<? extends FormCellSelectionDetailed> selectionDetailedItems) {
            Intrinsics.checkNotNullParameter(selectionDetailedItems, "selectionDetailedItems");
            this.title = str;
            this.selectionDetailedItems = selectionDetailedItems;
        }

        public /* synthetic */ SelectionDetailedBottomSheetUI(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, list);
        }

        public final List<FormCellSelectionDetailed> getSelectionDetailedItems() {
            return this.selectionDetailedItems;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: MfViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/MfViewModel$ButtonCtaUI;", "", "label", "", "callback", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getLabel", "()Ljava/lang/String;", "getCallback", "()Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
    public static class ButtonCtaUI {
        public static final int $stable = 8;
        private final View.OnClickListener callback;
        private final String label;

        public ButtonCtaUI(String label, View.OnClickListener callback) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.label = label;
            this.callback = callback;
        }

        public final View.OnClickListener getCallback() {
            return this.callback;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* compiled from: MfViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/MfViewModel$BottomSheetCtaUI;", "Lcom/moneyfarm/MfViewModel$ButtonCtaUI;", "label", "", "callback", "Landroid/view/View$OnClickListener;", "buttonStyle", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;Lcom/moneyfarm/ui/ButtonSimple$Style;)V", "getButtonStyle", "()Lcom/moneyfarm/ui/ButtonSimple$Style;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
    public static final class BottomSheetCtaUI extends ButtonCtaUI {
        public static final int $stable = 8;
        private final ButtonSimple.Style buttonStyle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BottomSheetCtaUI(String label, View.OnClickListener callback, ButtonSimple.Style buttonStyle) {
            super(label, callback);
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
            this.buttonStyle = buttonStyle;
        }

        public /* synthetic */ BottomSheetCtaUI(String str, View.OnClickListener onClickListener, ButtonSimple.Style.Primary primary, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, onClickListener, (i & 4) != 0 ? ButtonSimple.Style.Primary.INSTANCE : primary);
        }

        public final ButtonSimple.Style getButtonStyle() {
            return this.buttonStyle;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void showBottomSheet(BottomSheetUI bottomSheet) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        this.mShowBottomSheetLiveEvent.postValue(bottomSheet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void showComposeBottomSheet(ComposeBottomSheetCollector.UIContent composeBottomSheet) {
        Intrinsics.checkNotNullParameter(composeBottomSheet, "composeBottomSheet");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MfViewModel$showComposeBottomSheet$1(this, composeBottomSheet, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void hideComposeBottomSheet() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MfViewModel$hideComposeBottomSheet$1(this, null), 3, null);
    }

    public static /* synthetic */ void showBottomSheet$default(MfViewModel mfViewModel, String str, String str2, int i, IconInterface iconInterface, BottomSheetContent.Style style, BottomSheetUI.Type type, BottomSheetCtaUI bottomSheetCtaUI, BottomSheetCtaUI bottomSheetCtaUI2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBottomSheet");
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            iconInterface = HugeIcons.INSTANCE.getIcon("book-open-01");
        }
        if ((i2 & 16) != 0) {
            style = BottomSheetContent.Style.Info;
        }
        if ((i2 & 32) != 0) {
            type = BottomSheetUI.Type.Normal;
        }
        if ((i2 & 64) != 0) {
            bottomSheetCtaUI = new BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.MfViewModel$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MfViewModel.showBottomSheet$lambda$0(view);
                }
            }, ButtonSimple.Style.Secondary.INSTANCE);
        }
        if ((i2 & 128) != 0) {
            bottomSheetCtaUI2 = null;
        }
        mfViewModel.showBottomSheet(str, str2, i, iconInterface, style, type, bottomSheetCtaUI, bottomSheetCtaUI2);
    }

    protected final void showBottomSheet(String title, String markdown, int icon, IconInterface uniconsIcon, BottomSheetContent.Style style, BottomSheetUI.Type type, BottomSheetCtaUI positiveCta, BottomSheetCtaUI negativeCta) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(positiveCta, "positiveCta");
        showBottomSheet(new BottomSheetUI(title, markdown, positiveCta, negativeCta, icon, uniconsIcon, style, type));
    }
}
