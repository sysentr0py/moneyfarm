package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.sections.portfolio.PortfolioDetailViewModel;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioNotificationViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioNotificationViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\u001f\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioNotificationViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "notifications", "", "Lcom/moneyfarm/sections/portfolio/models/PortfolioNotificationViewHolderModel$Notification;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getNotifications", "()Ljava/util/List;", "Notification", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioNotificationViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final List<Notification> notifications;

    public /* synthetic */ PortfolioNotificationViewHolderModel(List list, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, viewHolderState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioNotificationViewHolderModel(List<Notification> notifications, ViewHolderState state) {
        super(state, AbsPortfolioViewHolderModel.Weight.Notification, "portfolio-notifications", PortfolioDetailCardType.Notification, null, null, null);
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        Intrinsics.checkNotNullParameter(state, "state");
        this.notifications = CollectionsKt.sortedWith(notifications, new Comparator() { // from class: com.moneyfarm.sections.portfolio.models.PortfolioNotificationViewHolderModel$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((PortfolioNotificationViewHolderModel.Notification) t).getType().ordinal()), Integer.valueOf(((PortfolioNotificationViewHolderModel.Notification) t2).getType().ordinal()));
            }
        });
    }

    public final List<Notification> getNotifications() {
        return this.notifications;
    }

    /* compiled from: PortfolioNotificationViewHolderModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\"B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioNotificationViewHolderModel$Notification;", "", "title", "", "message", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "type", "Lcom/moneyfarm/sections/portfolio/models/PortfolioNotificationViewHolderModel$Notification$Type;", UrlHandler.ACTION, "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/AlertStyle;Lcom/moneyfarm/sections/portfolio/models/PortfolioNotificationViewHolderModel$Notification$Type;Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getType", "()Lcom/moneyfarm/sections/portfolio/models/PortfolioNotificationViewHolderModel$Notification$Type;", "getAction", "()Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Notification {
        public static final int $stable = 8;
        private final PortfolioDetailViewModel.PortfolioDetailAction action;
        private final String message;
        private final AlertStyle style;
        private final String title;
        private final Type type;

        public static /* synthetic */ Notification copy$default(Notification notification, String str, String str2, AlertStyle alertStyle, Type type, PortfolioDetailViewModel.PortfolioDetailAction portfolioDetailAction, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notification.title;
            }
            if ((i & 2) != 0) {
                str2 = notification.message;
            }
            if ((i & 4) != 0) {
                alertStyle = notification.style;
            }
            if ((i & 8) != 0) {
                type = notification.type;
            }
            if ((i & 16) != 0) {
                portfolioDetailAction = notification.action;
            }
            PortfolioDetailViewModel.PortfolioDetailAction portfolioDetailAction2 = portfolioDetailAction;
            AlertStyle alertStyle2 = alertStyle;
            return notification.copy(str, str2, alertStyle2, type, portfolioDetailAction2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component3, reason: from getter */
        public final AlertStyle getStyle() {
            return this.style;
        }

        /* renamed from: component4, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        /* renamed from: component5, reason: from getter */
        public final PortfolioDetailViewModel.PortfolioDetailAction getAction() {
            return this.action;
        }

        public final Notification copy(String title, String message, AlertStyle style, Type type, PortfolioDetailViewModel.PortfolioDetailAction action) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Notification(title, message, style, type, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Notification)) {
                return false;
            }
            Notification notification = (Notification) other;
            return Intrinsics.areEqual(this.title, notification.title) && Intrinsics.areEqual(this.message, notification.message) && Intrinsics.areEqual(this.style, notification.style) && this.type == notification.type && Intrinsics.areEqual(this.action, notification.action);
        }

        public int hashCode() {
            String str = this.title;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            int hashCode2 = (((((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.style.hashCode()) * 31) + this.type.hashCode()) * 31;
            PortfolioDetailViewModel.PortfolioDetailAction portfolioDetailAction = this.action;
            return hashCode2 + (portfolioDetailAction != null ? portfolioDetailAction.hashCode() : 0);
        }

        public String toString() {
            return "Notification(title=" + this.title + ", message=" + this.message + ", style=" + this.style + ", type=" + this.type + ", action=" + this.action + ")";
        }

        public Notification(String str, String str2, AlertStyle style, Type type, PortfolioDetailViewModel.PortfolioDetailAction portfolioDetailAction) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(type, "type");
            this.title = str;
            this.message = str2;
            this.style = style;
            this.type = type;
            this.action = portfolioDetailAction;
        }

        public /* synthetic */ Notification(String str, String str2, AlertStyle alertStyle, Type type, PortfolioDetailViewModel.PortfolioDetailAction portfolioDetailAction, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, alertStyle, type, (i & 16) != 0 ? null : portfolioDetailAction);
        }

        public final PortfolioDetailViewModel.PortfolioDetailAction getAction() {
            return this.action;
        }

        public final String getMessage() {
            return this.message;
        }

        public final AlertStyle getStyle() {
            return this.style;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Type getType() {
            return this.type;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: PortfolioNotificationViewHolderModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioNotificationViewHolderModel$Notification$Type;", "", "<init>", "(Ljava/lang/String;I)V", "UnsuitablePortfolio", "EmptyState", "DirectDebit", "Disinvestment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type UnsuitablePortfolio = new Type("UnsuitablePortfolio", 0);
            public static final Type EmptyState = new Type("EmptyState", 1);
            public static final Type DirectDebit = new Type("DirectDebit", 2);
            public static final Type Disinvestment = new Type("Disinvestment", 3);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{UnsuitablePortfolio, EmptyState, DirectDebit, Disinvestment};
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

            private Type(String str, int i) {
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }
}
