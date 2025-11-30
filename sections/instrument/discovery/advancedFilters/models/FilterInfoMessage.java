package com.moneyfarm.sections.instrument.discovery.advancedFilters.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdvancedFilterGroup.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/FilterInfoMessage;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "description", "buttonMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getDescription-JxLJQgU", "getButtonMessage-JxLJQgU", "component1", "component1-JxLJQgU", "component2", "component2-JxLJQgU", "component3", "component3-JxLJQgU", "copy", "copy-zPC9UQk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/FilterInfoMessage;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class FilterInfoMessage {
    public static final int $stable = 0;
    private final String buttonMessage;
    private final String description;
    private final String title;

    public /* synthetic */ FilterInfoMessage(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3);
    }

    /* renamed from: copy-zPC9UQk$default, reason: not valid java name */
    public static /* synthetic */ FilterInfoMessage m19472copyzPC9UQk$default(FilterInfoMessage filterInfoMessage, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = filterInfoMessage.title;
        }
        if ((i & 2) != 0) {
            str2 = filterInfoMessage.description;
        }
        if ((i & 4) != 0) {
            str3 = filterInfoMessage.buttonMessage;
        }
        return filterInfoMessage.m19476copyzPC9UQk(str, str2, str3);
    }

    /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3-JxLJQgU, reason: not valid java name and from getter */
    public final String getButtonMessage() {
        return this.buttonMessage;
    }

    /* renamed from: copy-zPC9UQk, reason: not valid java name */
    public final FilterInfoMessage m19476copyzPC9UQk(String title, String description, String buttonMessage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(buttonMessage, "buttonMessage");
        return new FilterInfoMessage(title, description, buttonMessage, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterInfoMessage)) {
            return false;
        }
        FilterInfoMessage filterInfoMessage = (FilterInfoMessage) other;
        return MfSSmithersKey.m12706equalsimpl0(this.title, filterInfoMessage.title) && MfSSmithersKey.m12706equalsimpl0(this.description, filterInfoMessage.description) && MfSSmithersKey.m12706equalsimpl0(this.buttonMessage, filterInfoMessage.buttonMessage);
    }

    public int hashCode() {
        return (((MfSSmithersKey.m12707hashCodeimpl(this.title) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.description)) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.buttonMessage);
    }

    public String toString() {
        return "FilterInfoMessage(title=" + MfSSmithersKey.m12708toStringimpl(this.title) + ", description=" + MfSSmithersKey.m12708toStringimpl(this.description) + ", buttonMessage=" + MfSSmithersKey.m12708toStringimpl(this.buttonMessage) + ")";
    }

    private FilterInfoMessage(String title, String description, String buttonMessage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(buttonMessage, "buttonMessage");
        this.title = title;
        this.description = description;
        this.buttonMessage = buttonMessage;
    }

    public /* synthetic */ FilterInfoMessage(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU() : str3, null);
    }

    /* renamed from: getButtonMessage-JxLJQgU, reason: not valid java name */
    public final String m19477getButtonMessageJxLJQgU() {
        return this.buttonMessage;
    }

    /* renamed from: getDescription-JxLJQgU, reason: not valid java name */
    public final String m19478getDescriptionJxLJQgU() {
        return this.description;
    }

    /* renamed from: getTitle-JxLJQgU, reason: not valid java name */
    public final String m19479getTitleJxLJQgU() {
        return this.title;
    }
}
