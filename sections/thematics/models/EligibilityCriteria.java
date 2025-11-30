package com.moneyfarm.sections.thematics.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EligibilityCriteria.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/thematics/models/EligibilityCriteria;", "", "text", "", "respected", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getRespected", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class EligibilityCriteria {
    public static final int $stable = 0;
    private final boolean respected;
    private final String text;

    public static /* synthetic */ EligibilityCriteria copy$default(EligibilityCriteria eligibilityCriteria, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eligibilityCriteria.text;
        }
        if ((i & 2) != 0) {
            z = eligibilityCriteria.respected;
        }
        return eligibilityCriteria.copy(str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getRespected() {
        return this.respected;
    }

    public final EligibilityCriteria copy(String text, boolean respected) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new EligibilityCriteria(text, respected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EligibilityCriteria)) {
            return false;
        }
        EligibilityCriteria eligibilityCriteria = (EligibilityCriteria) other;
        return Intrinsics.areEqual(this.text, eligibilityCriteria.text) && this.respected == eligibilityCriteria.respected;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + Boolean.hashCode(this.respected);
    }

    public String toString() {
        return "EligibilityCriteria(text=" + this.text + ", respected=" + this.respected + ")";
    }

    public EligibilityCriteria(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.respected = z;
    }

    public final boolean getRespected() {
        return this.respected;
    }

    public final String getText() {
        return this.text;
    }
}
