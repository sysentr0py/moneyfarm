package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ui.StoryCardsSlider;
import com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdvantagesStoryRow.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003J@\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/AdvantagesStoryRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "trustPilotIndex", "", "customTracker", "Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/util/List;Ljava/lang/Integer;Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getEntries", "()Ljava/util/List;", "getTrustPilotIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCustomTracker", "()Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", "component1", "component2", "component3", "component4", "copy", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/util/List;Ljava/lang/Integer;Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;)Lcom/moneyfarm/sections/dashboard/shared/models/AdvantagesStoryRow;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class AdvantagesStoryRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final IStoryCarouselTracking customTracker;
    private final List<StoryCardsSlider.StoryCardItem> entries;
    private final PlatformEntity platform;
    private final Integer trustPilotIndex;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdvantagesStoryRow copy$default(AdvantagesStoryRow advantagesStoryRow, PlatformEntity platformEntity, List list, Integer num, IStoryCarouselTracking iStoryCarouselTracking, int i, Object obj) {
        if ((i & 1) != 0) {
            platformEntity = advantagesStoryRow.platform;
        }
        if ((i & 2) != 0) {
            list = advantagesStoryRow.entries;
        }
        if ((i & 4) != 0) {
            num = advantagesStoryRow.trustPilotIndex;
        }
        if ((i & 8) != 0) {
            iStoryCarouselTracking = advantagesStoryRow.customTracker;
        }
        return advantagesStoryRow.copy(platformEntity, list, num, iStoryCarouselTracking);
    }

    /* renamed from: component1, reason: from getter */
    public final PlatformEntity getPlatform() {
        return this.platform;
    }

    public final List<StoryCardsSlider.StoryCardItem> component2() {
        return this.entries;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getTrustPilotIndex() {
        return this.trustPilotIndex;
    }

    /* renamed from: component4, reason: from getter */
    public final IStoryCarouselTracking getCustomTracker() {
        return this.customTracker;
    }

    public final AdvantagesStoryRow copy(PlatformEntity platform, List<StoryCardsSlider.StoryCardItem> entries, Integer trustPilotIndex, IStoryCarouselTracking customTracker) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new AdvantagesStoryRow(platform, entries, trustPilotIndex, customTracker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvantagesStoryRow)) {
            return false;
        }
        AdvantagesStoryRow advantagesStoryRow = (AdvantagesStoryRow) other;
        return this.platform == advantagesStoryRow.platform && Intrinsics.areEqual(this.entries, advantagesStoryRow.entries) && Intrinsics.areEqual(this.trustPilotIndex, advantagesStoryRow.trustPilotIndex) && Intrinsics.areEqual(this.customTracker, advantagesStoryRow.customTracker);
    }

    public int hashCode() {
        int hashCode = ((this.platform.hashCode() * 31) + this.entries.hashCode()) * 31;
        Integer num = this.trustPilotIndex;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        IStoryCarouselTracking iStoryCarouselTracking = this.customTracker;
        return hashCode2 + (iStoryCarouselTracking != null ? iStoryCarouselTracking.hashCode() : 0);
    }

    public String toString() {
        return "AdvantagesStoryRow(platform=" + this.platform + ", entries=" + this.entries + ", trustPilotIndex=" + this.trustPilotIndex + ", customTracker=" + this.customTracker + ")";
    }

    public /* synthetic */ AdvantagesStoryRow(PlatformEntity platformEntity, List list, Integer num, IStoryCarouselTracking iStoryCarouselTracking, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(platformEntity, list, (i & 4) != 0 ? null : num, iStoryCarouselTracking);
    }

    public final IStoryCarouselTracking getCustomTracker() {
        return this.customTracker;
    }

    public final List<StoryCardsSlider.StoryCardItem> getEntries() {
        return this.entries;
    }

    public final PlatformEntity getPlatform() {
        return this.platform;
    }

    public final Integer getTrustPilotIndex() {
        return this.trustPilotIndex;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvantagesStoryRow(PlatformEntity platform, List<StoryCardsSlider.StoryCardItem> entries, Integer num, IStoryCarouselTracking iStoryCarouselTracking) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.platform = platform;
        this.entries = entries;
        this.trustPilotIndex = num;
        this.customTracker = iStoryCarouselTracking;
    }
}
