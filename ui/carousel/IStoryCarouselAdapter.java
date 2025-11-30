package com.moneyfarm.ui.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* compiled from: IStoryCarouselAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0006H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/carousel/IStoryCarouselAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "", "getStoryId", "", "getStoriesCount", "", "getStoryItem", "position", "(I)Ljava/lang/Object;", "onCreateStoryView", "Landroid/view/View;", "viewGroup", "Landroid/view/ViewGroup;", "onBindStoryView", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface IStoryCarouselAdapter<T> {
    int getStoriesCount();

    String getStoryId();

    T getStoryItem(int position);

    void onBindStoryView(int position);

    View onCreateStoryView(ViewGroup viewGroup);
}
