package com.moneyfarm.ds.composables.models;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.components.models.Illustration;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActionCardImage.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0010\u0011R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ActionCardImage;", "", "illustration", "Lcom/moneyfarm/ds/components/models/Illustration;", "getIllustration", "()Lcom/moneyfarm/ds/components/models/Illustration;", "clipToShape", "", "getClipToShape", "()Z", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "placeholder", "getPlaceholder", "Left", "Right", "Lcom/moneyfarm/ds/composables/models/ActionCardImage$Left;", "Lcom/moneyfarm/ds/composables/models/ActionCardImage$Right;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface ActionCardImage {
    boolean getClipToShape();

    Illustration getIllustration();

    Illustration getPlaceholder();

    Shape getShape();

    /* compiled from: ActionCardImage.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ActionCardImage$Left;", "Lcom/moneyfarm/ds/composables/models/ActionCardImage;", "illustration", "Lcom/moneyfarm/ds/components/models/Illustration;", "clipToShape", "", "placeholder", "<init>", "(Lcom/moneyfarm/ds/components/models/Illustration;ZLcom/moneyfarm/ds/components/models/Illustration;)V", "(Lcom/moneyfarm/ds/components/models/Illustration;Z)V", "getIllustration", "()Lcom/moneyfarm/ds/components/models/Illustration;", "getClipToShape", "()Z", "getPlaceholder", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Left implements ActionCardImage {
        public static final int $stable = 0;
        private final boolean clipToShape;
        private final Illustration illustration;
        private final Illustration placeholder;
        private final Shape shape;

        public static /* synthetic */ Left copy$default(Left left, Illustration illustration, boolean z, Illustration illustration2, int i, Object obj) {
            if ((i & 1) != 0) {
                illustration = left.illustration;
            }
            if ((i & 2) != 0) {
                z = left.clipToShape;
            }
            if ((i & 4) != 0) {
                illustration2 = left.placeholder;
            }
            return left.copy(illustration, z, illustration2);
        }

        /* renamed from: component1, reason: from getter */
        public final Illustration getIllustration() {
            return this.illustration;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getClipToShape() {
            return this.clipToShape;
        }

        /* renamed from: component3, reason: from getter */
        public final Illustration getPlaceholder() {
            return this.placeholder;
        }

        public final Left copy(Illustration illustration, boolean clipToShape, Illustration placeholder) {
            Intrinsics.checkNotNullParameter(illustration, "illustration");
            return new Left(illustration, clipToShape, placeholder);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Left)) {
                return false;
            }
            Left left = (Left) other;
            return Intrinsics.areEqual(this.illustration, left.illustration) && this.clipToShape == left.clipToShape && Intrinsics.areEqual(this.placeholder, left.placeholder);
        }

        public int hashCode() {
            int hashCode = ((this.illustration.hashCode() * 31) + Boolean.hashCode(this.clipToShape)) * 31;
            Illustration illustration = this.placeholder;
            return hashCode + (illustration == null ? 0 : illustration.hashCode());
        }

        public String toString() {
            return "Left(illustration=" + this.illustration + ", clipToShape=" + this.clipToShape + ", placeholder=" + this.placeholder + ")";
        }

        public Left(Illustration illustration, boolean z, Illustration illustration2) {
            Intrinsics.checkNotNullParameter(illustration, "illustration");
            this.illustration = illustration;
            this.clipToShape = z;
            this.placeholder = illustration2;
            this.shape = RoundedCornerShapeKt.getCircleShape();
        }

        @Override // com.moneyfarm.ds.composables.models.ActionCardImage
        public Illustration getIllustration() {
            return this.illustration;
        }

        @Override // com.moneyfarm.ds.composables.models.ActionCardImage
        public boolean getClipToShape() {
            return this.clipToShape;
        }

        public /* synthetic */ Left(Illustration illustration, boolean z, Illustration illustration2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(illustration, (i & 2) != 0 ? true : z, (i & 4) != 0 ? Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.empty_state_image_placeholder)) : illustration2);
        }

        @Override // com.moneyfarm.ds.composables.models.ActionCardImage
        public Illustration getPlaceholder() {
            return this.placeholder;
        }

        @Override // com.moneyfarm.ds.composables.models.ActionCardImage
        public Shape getShape() {
            return this.shape;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Left(Illustration illustration, boolean z) {
            this(illustration, z, Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.empty_state_image_placeholder)));
            Intrinsics.checkNotNullParameter(illustration, "illustration");
        }

        public /* synthetic */ Left(Illustration illustration, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(illustration, (i & 2) != 0 ? true : z);
        }
    }

    /* compiled from: ActionCardImage.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ActionCardImage$Right;", "Lcom/moneyfarm/ds/composables/models/ActionCardImage;", "illustration", "Lcom/moneyfarm/ds/components/models/Illustration;", "clipToShape", "", "placeholder", "<init>", "(Lcom/moneyfarm/ds/components/models/Illustration;ZLcom/moneyfarm/ds/components/models/Illustration;)V", "(Lcom/moneyfarm/ds/components/models/Illustration;Z)V", "getIllustration", "()Lcom/moneyfarm/ds/components/models/Illustration;", "getClipToShape", "()Z", "getPlaceholder", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Right implements ActionCardImage {
        public static final int $stable = 0;
        private final boolean clipToShape;
        private final Illustration illustration;
        private final Illustration placeholder;
        private final Shape shape;

        public static /* synthetic */ Right copy$default(Right right, Illustration illustration, boolean z, Illustration illustration2, int i, Object obj) {
            if ((i & 1) != 0) {
                illustration = right.illustration;
            }
            if ((i & 2) != 0) {
                z = right.clipToShape;
            }
            if ((i & 4) != 0) {
                illustration2 = right.placeholder;
            }
            return right.copy(illustration, z, illustration2);
        }

        /* renamed from: component1, reason: from getter */
        public final Illustration getIllustration() {
            return this.illustration;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getClipToShape() {
            return this.clipToShape;
        }

        /* renamed from: component3, reason: from getter */
        public final Illustration getPlaceholder() {
            return this.placeholder;
        }

        public final Right copy(Illustration illustration, boolean clipToShape, Illustration placeholder) {
            Intrinsics.checkNotNullParameter(illustration, "illustration");
            return new Right(illustration, clipToShape, placeholder);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Right)) {
                return false;
            }
            Right right = (Right) other;
            return Intrinsics.areEqual(this.illustration, right.illustration) && this.clipToShape == right.clipToShape && Intrinsics.areEqual(this.placeholder, right.placeholder);
        }

        public int hashCode() {
            int hashCode = ((this.illustration.hashCode() * 31) + Boolean.hashCode(this.clipToShape)) * 31;
            Illustration illustration = this.placeholder;
            return hashCode + (illustration == null ? 0 : illustration.hashCode());
        }

        public String toString() {
            return "Right(illustration=" + this.illustration + ", clipToShape=" + this.clipToShape + ", placeholder=" + this.placeholder + ")";
        }

        public Right(Illustration illustration, boolean z, Illustration illustration2) {
            Intrinsics.checkNotNullParameter(illustration, "illustration");
            this.illustration = illustration;
            this.clipToShape = z;
            this.placeholder = illustration2;
            this.shape = RoundedCornerShapeKt.getCircleShape();
        }

        @Override // com.moneyfarm.ds.composables.models.ActionCardImage
        public Illustration getIllustration() {
            return this.illustration;
        }

        @Override // com.moneyfarm.ds.composables.models.ActionCardImage
        public boolean getClipToShape() {
            return this.clipToShape;
        }

        public /* synthetic */ Right(Illustration illustration, boolean z, Illustration illustration2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(illustration, (i & 2) != 0 ? true : z, (i & 4) != 0 ? Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.empty_state_image_placeholder)) : illustration2);
        }

        @Override // com.moneyfarm.ds.composables.models.ActionCardImage
        public Illustration getPlaceholder() {
            return this.placeholder;
        }

        @Override // com.moneyfarm.ds.composables.models.ActionCardImage
        public Shape getShape() {
            return this.shape;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Right(Illustration illustration, boolean z) {
            this(illustration, z, Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.empty_state_image_placeholder)));
            Intrinsics.checkNotNullParameter(illustration, "illustration");
        }

        public /* synthetic */ Right(Illustration illustration, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(illustration, (i & 2) != 0 ? true : z);
        }
    }
}
