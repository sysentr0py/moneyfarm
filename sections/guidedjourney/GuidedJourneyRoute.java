package com.moneyfarm.sections.guidedjourney;

import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.navigation.routing.RouteById;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyFragmentArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GuidedJourneyRoute.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyRoute;", "Lcom/moneyfarm/navigation/routing/RouteById;", "id", "", "<init>", "(I)V", "Root", "Step", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyRoute$Root;", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyRoute$Step;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class GuidedJourneyRoute extends RouteById {
    public static final int $stable = 0;

    public /* synthetic */ GuidedJourneyRoute(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private GuidedJourneyRoute(int i) {
        super(i);
    }

    /* compiled from: GuidedJourneyRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0013\u0010\u0002\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyRoute$Root;", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyRoute;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "entryPoint", "", "keysPrefix", TypedValues.AttributesType.S_TARGET, "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getEntryPoint", "()Ljava/lang/String;", "getKeysPrefix", "getTarget", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Root extends GuidedJourneyRoute {
        public static final int $stable = 0;
        private final String entryPoint;
        private final String keysPrefix;
        private final PlatformEntity platform;
        private final String target;

        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        public final String getEntryPoint() {
            return this.entryPoint;
        }

        public final String getKeysPrefix() {
            return this.keysPrefix;
        }

        public final String getTarget() {
            return this.target;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Root(PlatformEntity platform, String entryPoint, String keysPrefix, String target) {
            super(R.id.guided_journey_root, null);
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            Intrinsics.checkNotNullParameter(keysPrefix, "keysPrefix");
            Intrinsics.checkNotNullParameter(target, "target");
            this.platform = platform;
            this.entryPoint = entryPoint;
            this.keysPrefix = keysPrefix;
            this.target = target;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new GuidedJourneyFragmentArgs.Builder(this.platform, this.entryPoint, this.keysPrefix, this.target).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: GuidedJourneyRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0013\u0010\u0002\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyRoute$Step;", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyRoute;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "entryPoint", "", "keysPrefix", TypedValues.AttributesType.S_TARGET, "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getEntryPoint", "()Ljava/lang/String;", "getKeysPrefix", "getTarget", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Step extends GuidedJourneyRoute {
        public static final int $stable = 0;
        private final String entryPoint;
        private final String keysPrefix;
        private final PlatformEntity platform;
        private final String target;

        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        public final String getEntryPoint() {
            return this.entryPoint;
        }

        public final String getKeysPrefix() {
            return this.keysPrefix;
        }

        public final String getTarget() {
            return this.target;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Step(PlatformEntity platform, String entryPoint, String keysPrefix, String target) {
            super(R.id.guided_journey, null);
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            Intrinsics.checkNotNullParameter(keysPrefix, "keysPrefix");
            Intrinsics.checkNotNullParameter(target, "target");
            this.platform = platform;
            this.entryPoint = entryPoint;
            this.keysPrefix = keysPrefix;
            this.target = target;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new GuidedJourneyFragmentArgs.Builder(this.platform, this.entryPoint, this.keysPrefix, this.target).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }
}
