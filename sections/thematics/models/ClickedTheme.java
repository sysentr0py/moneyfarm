package com.moneyfarm.sections.thematics.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClickedTheme.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/thematics/models/ClickedTheme;", "", "id", "", "availableThemes", "Ljava/util/ArrayList;", "Lcom/moneyfarm/sections/thematics/models/Theme;", "Lkotlin/collections/ArrayList;", "selectedThemes", "", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getAvailableThemes", "()Ljava/util/ArrayList;", "getSelectedThemes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class ClickedTheme {
    public static final int $stable = 8;
    private final ArrayList<Theme> availableThemes;
    private final String id;
    private final List<String> selectedThemes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClickedTheme copy$default(ClickedTheme clickedTheme, String str, ArrayList arrayList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clickedTheme.id;
        }
        if ((i & 2) != 0) {
            arrayList = clickedTheme.availableThemes;
        }
        if ((i & 4) != 0) {
            list = clickedTheme.selectedThemes;
        }
        return clickedTheme.copy(str, arrayList, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final ArrayList<Theme> component2() {
        return this.availableThemes;
    }

    public final List<String> component3() {
        return this.selectedThemes;
    }

    public final ClickedTheme copy(String id, ArrayList<Theme> availableThemes, List<String> selectedThemes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(availableThemes, "availableThemes");
        Intrinsics.checkNotNullParameter(selectedThemes, "selectedThemes");
        return new ClickedTheme(id, availableThemes, selectedThemes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClickedTheme)) {
            return false;
        }
        ClickedTheme clickedTheme = (ClickedTheme) other;
        return Intrinsics.areEqual(this.id, clickedTheme.id) && Intrinsics.areEqual(this.availableThemes, clickedTheme.availableThemes) && Intrinsics.areEqual(this.selectedThemes, clickedTheme.selectedThemes);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.availableThemes.hashCode()) * 31) + this.selectedThemes.hashCode();
    }

    public String toString() {
        return "ClickedTheme(id=" + this.id + ", availableThemes=" + this.availableThemes + ", selectedThemes=" + this.selectedThemes + ")";
    }

    public ClickedTheme(String id, ArrayList<Theme> availableThemes, List<String> selectedThemes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(availableThemes, "availableThemes");
        Intrinsics.checkNotNullParameter(selectedThemes, "selectedThemes");
        this.id = id;
        this.availableThemes = availableThemes;
        this.selectedThemes = selectedThemes;
    }

    public final ArrayList<Theme> getAvailableThemes() {
        return this.availableThemes;
    }

    public final String getId() {
        return this.id;
    }

    public final List<String> getSelectedThemes() {
        return this.selectedThemes;
    }
}
