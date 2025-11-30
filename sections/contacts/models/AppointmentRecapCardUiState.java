package com.moneyfarm.sections.contacts.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppointmentRecapCardUiState.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState;", "", "title", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "how", "Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState$Entry;", "when", "ctaEdit", "ctaDelete", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState$Entry;Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState$Entry;Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState$Entry;Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState$Entry;)V", "getTitle", "()Ljava/lang/String;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getHow", "()Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState$Entry;", "getWhen", "getCtaEdit", "getCtaDelete", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class AppointmentRecapCardUiState {
    public static final int $stable = 8;
    private final Entry ctaDelete;
    private final Entry ctaEdit;
    private final Entry how;
    private final IconInterface icon;
    private final String title;
    private final Entry when;

    public static /* synthetic */ AppointmentRecapCardUiState copy$default(AppointmentRecapCardUiState appointmentRecapCardUiState, String str, IconInterface iconInterface, Entry entry, Entry entry2, Entry entry3, Entry entry4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appointmentRecapCardUiState.title;
        }
        if ((i & 2) != 0) {
            iconInterface = appointmentRecapCardUiState.icon;
        }
        if ((i & 4) != 0) {
            entry = appointmentRecapCardUiState.how;
        }
        if ((i & 8) != 0) {
            entry2 = appointmentRecapCardUiState.when;
        }
        if ((i & 16) != 0) {
            entry3 = appointmentRecapCardUiState.ctaEdit;
        }
        if ((i & 32) != 0) {
            entry4 = appointmentRecapCardUiState.ctaDelete;
        }
        Entry entry5 = entry3;
        Entry entry6 = entry4;
        return appointmentRecapCardUiState.copy(str, iconInterface, entry, entry2, entry5, entry6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final IconInterface getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final Entry getHow() {
        return this.how;
    }

    /* renamed from: component4, reason: from getter */
    public final Entry getWhen() {
        return this.when;
    }

    /* renamed from: component5, reason: from getter */
    public final Entry getCtaEdit() {
        return this.ctaEdit;
    }

    /* renamed from: component6, reason: from getter */
    public final Entry getCtaDelete() {
        return this.ctaDelete;
    }

    public final AppointmentRecapCardUiState copy(String title, IconInterface icon, Entry how, Entry when, Entry ctaEdit, Entry ctaDelete) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(how, "how");
        Intrinsics.checkNotNullParameter(when, "when");
        Intrinsics.checkNotNullParameter(ctaEdit, "ctaEdit");
        Intrinsics.checkNotNullParameter(ctaDelete, "ctaDelete");
        return new AppointmentRecapCardUiState(title, icon, how, when, ctaEdit, ctaDelete);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppointmentRecapCardUiState)) {
            return false;
        }
        AppointmentRecapCardUiState appointmentRecapCardUiState = (AppointmentRecapCardUiState) other;
        return Intrinsics.areEqual(this.title, appointmentRecapCardUiState.title) && Intrinsics.areEqual(this.icon, appointmentRecapCardUiState.icon) && Intrinsics.areEqual(this.how, appointmentRecapCardUiState.how) && Intrinsics.areEqual(this.when, appointmentRecapCardUiState.when) && Intrinsics.areEqual(this.ctaEdit, appointmentRecapCardUiState.ctaEdit) && Intrinsics.areEqual(this.ctaDelete, appointmentRecapCardUiState.ctaDelete);
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.icon.hashCode()) * 31) + this.how.hashCode()) * 31) + this.when.hashCode()) * 31) + this.ctaEdit.hashCode()) * 31) + this.ctaDelete.hashCode();
    }

    public String toString() {
        return "AppointmentRecapCardUiState(title=" + this.title + ", icon=" + this.icon + ", how=" + this.how + ", when=" + this.when + ", ctaEdit=" + this.ctaEdit + ", ctaDelete=" + this.ctaDelete + ")";
    }

    /* compiled from: AppointmentRecapCardUiState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState$Entry;", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "label", "", "<init>", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Entry {
        public static final int $stable = 8;
        private final IconInterface icon;
        private final String label;

        public static /* synthetic */ Entry copy$default(Entry entry, IconInterface iconInterface, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                iconInterface = entry.icon;
            }
            if ((i & 2) != 0) {
                str = entry.label;
            }
            return entry.copy(iconInterface, str);
        }

        /* renamed from: component1, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final Entry copy(IconInterface icon, String label) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(label, "label");
            return new Entry(icon, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.icon, entry.icon) && Intrinsics.areEqual(this.label, entry.label);
        }

        public int hashCode() {
            return (this.icon.hashCode() * 31) + this.label.hashCode();
        }

        public String toString() {
            return "Entry(icon=" + this.icon + ", label=" + this.label + ")";
        }

        public Entry(IconInterface icon, String label) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(label, "label");
            this.icon = icon;
            this.label = label;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    public AppointmentRecapCardUiState(String title, IconInterface icon, Entry how, Entry when, Entry ctaEdit, Entry ctaDelete) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(how, "how");
        Intrinsics.checkNotNullParameter(when, "when");
        Intrinsics.checkNotNullParameter(ctaEdit, "ctaEdit");
        Intrinsics.checkNotNullParameter(ctaDelete, "ctaDelete");
        this.title = title;
        this.icon = icon;
        this.how = how;
        this.when = when;
        this.ctaEdit = ctaEdit;
        this.ctaDelete = ctaDelete;
    }

    public final Entry getCtaDelete() {
        return this.ctaDelete;
    }

    public final Entry getCtaEdit() {
        return this.ctaEdit;
    }

    public final Entry getHow() {
        return this.how;
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Entry getWhen() {
        return this.when;
    }
}
