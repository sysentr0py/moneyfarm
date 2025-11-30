package com.moneyfarm.sections.discoverisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AlertStyle;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiscoverIsa.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/discoverisa/UiState;", "", "title", "", "subtitle", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/discoverisa/UiState$Entry;", "alert", "Lcom/moneyfarm/sections/discoverisa/UiState$Alert;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/sections/discoverisa/UiState$Alert;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getEntries", "()Ljava/util/List;", "getAlert", "()Lcom/moneyfarm/sections/discoverisa/UiState$Alert;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Entry", "Alert", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class UiState {
    public static final int $stable = 8;
    private final Alert alert;
    private final List<Entry> entries;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UiState copy$default(UiState uiState, String str, String str2, List list, Alert alert, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uiState.title;
        }
        if ((i & 2) != 0) {
            str2 = uiState.subtitle;
        }
        if ((i & 4) != 0) {
            list = uiState.entries;
        }
        if ((i & 8) != 0) {
            alert = uiState.alert;
        }
        return uiState.copy(str, str2, list, alert);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<Entry> component3() {
        return this.entries;
    }

    /* renamed from: component4, reason: from getter */
    public final Alert getAlert() {
        return this.alert;
    }

    public final UiState copy(String title, String subtitle, List<Entry> entries, Alert alert) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new UiState(title, subtitle, entries, alert);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiState)) {
            return false;
        }
        UiState uiState = (UiState) other;
        return Intrinsics.areEqual(this.title, uiState.title) && Intrinsics.areEqual(this.subtitle, uiState.subtitle) && Intrinsics.areEqual(this.entries, uiState.entries) && Intrinsics.areEqual(this.alert, uiState.alert);
    }

    public int hashCode() {
        int hashCode = ((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.entries.hashCode()) * 31;
        Alert alert = this.alert;
        return hashCode + (alert == null ? 0 : alert.hashCode());
    }

    public String toString() {
        return "UiState(title=" + this.title + ", subtitle=" + this.subtitle + ", entries=" + this.entries + ", alert=" + this.alert + ")";
    }

    /* compiled from: DiscoverIsa.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/discoverisa/UiState$Entry;", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "title", "", "subtitle", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Entry {
        public static final int $stable = 8;
        private final IconInterface icon;
        private final Function0<Unit> onClick;
        private final String subtitle;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Entry copy$default(Entry entry, IconInterface iconInterface, String str, String str2, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                iconInterface = entry.icon;
            }
            if ((i & 2) != 0) {
                str = entry.title;
            }
            if ((i & 4) != 0) {
                str2 = entry.subtitle;
            }
            if ((i & 8) != 0) {
                function0 = entry.onClick;
            }
            return entry.copy(iconInterface, str, str2, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final Function0<Unit> component4() {
            return this.onClick;
        }

        public final Entry copy(IconInterface icon, String title, String subtitle, Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            return new Entry(icon, title, subtitle, onClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.icon, entry.icon) && Intrinsics.areEqual(this.title, entry.title) && Intrinsics.areEqual(this.subtitle, entry.subtitle) && Intrinsics.areEqual(this.onClick, entry.onClick);
        }

        public int hashCode() {
            return (((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.onClick.hashCode();
        }

        public String toString() {
            return "Entry(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", onClick=" + this.onClick + ")";
        }

        public Entry(IconInterface icon, String title, String subtitle, Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.icon = icon;
            this.title = title;
            this.subtitle = subtitle;
            this.onClick = onClick;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public UiState(String title, String subtitle, List<Entry> entries, Alert alert) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.title = title;
        this.subtitle = subtitle;
        this.entries = entries;
        this.alert = alert;
    }

    public final Alert getAlert() {
        return this.alert;
    }

    public final List<Entry> getEntries() {
        return this.entries;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    /* compiled from: DiscoverIsa.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/discoverisa/UiState$Alert;", "", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "message", "", "<init>", "(Lcom/moneyfarm/ds/composables/AlertStyle;Ljava/lang/String;)V", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Alert {
        public static final int $stable = 8;
        private final String message;
        private final AlertStyle style;

        public static /* synthetic */ Alert copy$default(Alert alert, AlertStyle alertStyle, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                alertStyle = alert.style;
            }
            if ((i & 2) != 0) {
                str = alert.message;
            }
            return alert.copy(alertStyle, str);
        }

        /* renamed from: component1, reason: from getter */
        public final AlertStyle getStyle() {
            return this.style;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Alert copy(AlertStyle style, String message) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Alert(style, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Alert)) {
                return false;
            }
            Alert alert = (Alert) other;
            return Intrinsics.areEqual(this.style, alert.style) && Intrinsics.areEqual(this.message, alert.message);
        }

        public int hashCode() {
            return (this.style.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "Alert(style=" + this.style + ", message=" + this.message + ")";
        }

        public Alert(AlertStyle style, String message) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(message, "message");
            this.style = style;
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }

        public final AlertStyle getStyle() {
            return this.style;
        }
    }
}
