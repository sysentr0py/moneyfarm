package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RemoteIconUIModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;", "", "url", "", "applyTint", "", "<init>", "(Ljava/lang/String;Z)V", "getUrl", "()Ljava/lang/String;", "getApplyTint", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class RemoteIconUIModel {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean applyTint;
    private final String url;

    public static /* synthetic */ RemoteIconUIModel copy$default(RemoteIconUIModel remoteIconUIModel, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteIconUIModel.url;
        }
        if ((i & 2) != 0) {
            z = remoteIconUIModel.applyTint;
        }
        return remoteIconUIModel.copy(str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getApplyTint() {
        return this.applyTint;
    }

    public final RemoteIconUIModel copy(String url, boolean applyTint) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new RemoteIconUIModel(url, applyTint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteIconUIModel)) {
            return false;
        }
        RemoteIconUIModel remoteIconUIModel = (RemoteIconUIModel) other;
        return Intrinsics.areEqual(this.url, remoteIconUIModel.url) && this.applyTint == remoteIconUIModel.applyTint;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + Boolean.hashCode(this.applyTint);
    }

    public String toString() {
        return "RemoteIconUIModel(url=" + this.url + ", applyTint=" + this.applyTint + ")";
    }

    public RemoteIconUIModel(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.applyTint = z;
    }

    public final boolean getApplyTint() {
        return this.applyTint;
    }

    public final String getUrl() {
        return this.url;
    }

    /* compiled from: RemoteIconUIModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel$Companion;", "", "<init>", "()V", "fromCollectionEntity", "Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;", "icon", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RemoteIconUIModel fromCollectionEntity(InstrumentCollectionEntity.Icon icon) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new RemoteIconUIModel(icon.getUrl(), icon.getColourMode() == InstrumentCollectionEntity.Icon.ColourMode.Tint);
        }
    }
}
