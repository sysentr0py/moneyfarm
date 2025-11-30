package com.moneyfarm.sections.signup.uimodel;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreSignupScreenUiModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/signup/uimodel/PreSignupScreenUiModel;", "", "title", "", "subtitle", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/signup/uimodel/PreSignupEntryUiModel;", "alerts", "Lcom/moneyfarm/sections/signup/uimodel/PreSignupAlertUiModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getEntries", "()Ljava/util/List;", "getAlerts", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class PreSignupScreenUiModel {
    public static final int $stable = 8;
    private final List<PreSignupAlertUiModel> alerts;
    private final List<PreSignupEntryUiModel> entries;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreSignupScreenUiModel copy$default(PreSignupScreenUiModel preSignupScreenUiModel, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preSignupScreenUiModel.title;
        }
        if ((i & 2) != 0) {
            str2 = preSignupScreenUiModel.subtitle;
        }
        if ((i & 4) != 0) {
            list = preSignupScreenUiModel.entries;
        }
        if ((i & 8) != 0) {
            list2 = preSignupScreenUiModel.alerts;
        }
        return preSignupScreenUiModel.copy(str, str2, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<PreSignupEntryUiModel> component3() {
        return this.entries;
    }

    public final List<PreSignupAlertUiModel> component4() {
        return this.alerts;
    }

    public final PreSignupScreenUiModel copy(String title, String subtitle, List<PreSignupEntryUiModel> entries, List<PreSignupAlertUiModel> alerts) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(alerts, "alerts");
        return new PreSignupScreenUiModel(title, subtitle, entries, alerts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreSignupScreenUiModel)) {
            return false;
        }
        PreSignupScreenUiModel preSignupScreenUiModel = (PreSignupScreenUiModel) other;
        return Intrinsics.areEqual(this.title, preSignupScreenUiModel.title) && Intrinsics.areEqual(this.subtitle, preSignupScreenUiModel.subtitle) && Intrinsics.areEqual(this.entries, preSignupScreenUiModel.entries) && Intrinsics.areEqual(this.alerts, preSignupScreenUiModel.alerts);
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.entries.hashCode()) * 31) + this.alerts.hashCode();
    }

    public String toString() {
        return "PreSignupScreenUiModel(title=" + this.title + ", subtitle=" + this.subtitle + ", entries=" + this.entries + ", alerts=" + this.alerts + ")";
    }

    public PreSignupScreenUiModel(String title, String subtitle, List<PreSignupEntryUiModel> entries, List<PreSignupAlertUiModel> alerts) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(alerts, "alerts");
        this.title = title;
        this.subtitle = subtitle;
        this.entries = entries;
        this.alerts = alerts;
    }

    public final List<PreSignupAlertUiModel> getAlerts() {
        return this.alerts;
    }

    public final List<PreSignupEntryUiModel> getEntries() {
        return this.entries;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }
}
