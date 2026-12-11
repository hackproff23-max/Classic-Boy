package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.services.s3.internal.ProgressReportingInputStream;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.util.RuntimeHttpUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements c.h.l.d, c.h.l.e {
    public static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC;
    public static final boolean ALLOW_THREAD_GAP_WORK;
    public static final boolean DEBUG = false;
    public static final int DEFAULT_ORIENTATION = 1;
    public static final boolean DISPATCH_TEMP_DETACH = false;
    public static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION;
    public static final boolean FORCE_INVALIDATE_DISPLAY_LIST;
    public static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    public static final boolean IGNORE_DETACHED_FOCUSED_CHILD;
    public static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    public static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    public static final int MAX_SCROLL_DURATION = 2000;
    public static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    public static final boolean POST_UPDATES_ON_ANIMATION;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    public static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    public static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    public static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    public static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    public static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    public static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    public static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    public static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    public static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    public static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    public static final Interpolator sQuinticInterpolator;
    public c.s.d.u mAccessibilityDelegate;
    public final AccessibilityManager mAccessibilityManager;
    public g mAdapter;
    public c.s.d.a mAdapterHelper;
    public boolean mAdapterUpdateDuringMeasure;
    public EdgeEffect mBottomGlow;
    public j mChildDrawingOrderCallback;
    public c.s.d.b mChildHelper;
    public boolean mClipToPadding;
    public boolean mDataSetHasChangedAfterLayout;
    public boolean mDispatchItemsChangedEvent;
    public int mDispatchScrollCounter;
    public int mEatenAccessibilityChangeFlags;
    public k mEdgeEffectFactory;
    public boolean mEnableFastScroller;
    public boolean mFirstLayoutComplete;
    public c.s.d.m mGapWorker;
    public boolean mHasFixedSize;
    public boolean mIgnoreMotionEventTillDown;
    public int mInitialTouchX;
    public int mInitialTouchY;
    public int mInterceptRequestLayoutDepth;
    public s mInterceptingOnItemTouchListener;
    public boolean mIsAttached;
    public l mItemAnimator;
    public l.b mItemAnimatorListener;
    public Runnable mItemAnimatorRunner;
    public final ArrayList<n> mItemDecorations;
    public boolean mItemsAddedOrRemoved;
    public boolean mItemsChanged;
    public int mLastTouchX;
    public int mLastTouchY;
    public o mLayout;
    public int mLayoutOrScrollCounter;
    public boolean mLayoutSuppressed;
    public boolean mLayoutWasDefered;
    public EdgeEffect mLeftGlow;
    public final int mMaxFlingVelocity;
    public final int mMinFlingVelocity;
    public final int[] mMinMaxLayoutPositions;
    public final int[] mNestedOffsets;
    public final x mObserver;
    public List<q> mOnChildAttachStateListeners;
    public r mOnFlingListener;
    public final ArrayList<s> mOnItemTouchListeners;
    public final List<d0> mPendingAccessibilityImportanceChange;
    public y mPendingSavedState;
    public boolean mPostedAnimatorRunner;
    public c.s.d.m.b mPrefetchRegistry;
    public boolean mPreserveFocusAfterLayout;
    public final v mRecycler;
    public w mRecyclerListener;
    public final int[] mReusableIntPair;
    public EdgeEffect mRightGlow;
    public float mScaledHorizontalScrollFactor;
    public float mScaledVerticalScrollFactor;
    public t mScrollListener;
    public List<t> mScrollListeners;
    public final int[] mScrollOffset;
    public int mScrollPointerId;
    public int mScrollState;
    public c.h.l.g mScrollingChildHelper;
    public final a0 mState;
    public final Rect mTempRect;
    public final Rect mTempRect2;
    public final RectF mTempRectF;
    public EdgeEffect mTopGlow;
    public int mTouchSlop;
    public final Runnable mUpdateChildViewsRunnable;
    public VelocityTracker mVelocityTracker;
    public final c0 mViewFlinger;
    public final c.s.d.z.b mViewInfoProcessCallback;
    public final c.s.d.z mViewInfoStore;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.mFirstLayoutComplete || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.mIsAttached) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.mLayoutSuppressed) {
                recyclerView2.mLayoutWasDefered = true;
            } else {
                recyclerView2.consumePendingUpdateOperations();
            }
        }
    }

    public static class a0 {
        public int a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f345b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f346c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f347d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f348e = 0;
        public boolean f = false;
        public boolean g = false;
        public boolean h = false;
        public boolean i = false;
        public boolean j = false;
        public boolean k = false;
        public int l;
        public long m;
        public int n;
        public int o;
        public int p;

        public int a() {
            return this.g ? this.f345b - this.f346c : this.f348e;
        }

        public void a(int i) {
            if ((this.f347d & i) != 0) {
                return;
            }
            StringBuilder sbA = d.a.a.a.a.a("Layout state should be one of ");
            sbA.append(Integer.toBinaryString(i));
            sbA.append(" but it is ");
            sbA.append(Integer.toBinaryString(this.f347d));
            throw new IllegalStateException(sbA.toString());
        }

        public String toString() {
            StringBuilder sbA = d.a.a.a.a.a("State{mTargetPosition=");
            sbA.append(this.a);
            sbA.append(", mData=");
            sbA.append((Object) null);
            sbA.append(", mItemCount=");
            sbA.append(this.f348e);
            sbA.append(", mIsMeasuring=");
            sbA.append(this.i);
            sbA.append(", mPreviousLayoutItemCount=");
            sbA.append(this.f345b);
            sbA.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sbA.append(this.f346c);
            sbA.append(", mStructureChanged=");
            sbA.append(this.f);
            sbA.append(", mInPreLayout=");
            sbA.append(this.g);
            sbA.append(", mRunSimpleAnimations=");
            sbA.append(this.j);
            sbA.append(", mRunPredictiveAnimations=");
            sbA.append(this.k);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = RecyclerView.this.mItemAnimator;
            if (lVar != null) {
                c.s.d.k kVar = (c.s.d.k) lVar;
                boolean z = !kVar.h.isEmpty();
                boolean z2 = !kVar.j.isEmpty();
                boolean z3 = !kVar.k.isEmpty();
                boolean z4 = !kVar.i.isEmpty();
                if (z || z2 || z4 || z3) {
                    for (d0 d0Var : kVar.h) {
                        View view = d0Var.a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        kVar.q.add(d0Var);
                        viewPropertyAnimatorAnimate.setDuration(kVar.f361d).alpha(0.0f).setListener(new c.s.d.f(kVar, d0Var, viewPropertyAnimatorAnimate, view)).start();
                    }
                    kVar.h.clear();
                    if (z2) {
                        ArrayList<c.s.d.k.b> arrayList = new ArrayList<>();
                        arrayList.addAll(kVar.j);
                        kVar.m.add(arrayList);
                        kVar.j.clear();
                        c.s.d.c cVar = new c.s.d.c(kVar, arrayList);
                        if (z) {
                            c.h.l.p.a(arrayList.get(0).a.a, cVar, kVar.f361d);
                        } else {
                            cVar.run();
                        }
                    }
                    if (z3) {
                        ArrayList<c.s.d.k.a> arrayList2 = new ArrayList<>();
                        arrayList2.addAll(kVar.k);
                        kVar.n.add(arrayList2);
                        kVar.k.clear();
                        c.s.d.d dVar = new c.s.d.d(kVar, arrayList2);
                        if (z) {
                            c.h.l.p.a(arrayList2.get(0).a.a, dVar, kVar.f361d);
                        } else {
                            dVar.run();
                        }
                    }
                    if (z4) {
                        ArrayList<d0> arrayList3 = new ArrayList<>();
                        arrayList3.addAll(kVar.i);
                        kVar.l.add(arrayList3);
                        kVar.i.clear();
                        c.s.d.e eVar = new c.s.d.e(kVar, arrayList3);
                        if (z || z2 || z3) {
                            c.h.l.p.a(arrayList3.get(0).a, eVar, Math.max(z2 ? kVar.f362e : 0L, z3 ? kVar.f : 0L) + (z ? kVar.f361d : 0L));
                        } else {
                            eVar.run();
                        }
                    }
                }
            }
            RecyclerView.this.mPostedAnimatorRunner = false;
        }
    }

    public static abstract class b0 {
    }

    public static class c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public class c0 implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public OverScroller f352d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Interpolator f353e = RecyclerView.sQuinticInterpolator;
        public boolean f = false;
        public boolean g = false;

        public c0() {
            this.f352d = new OverScroller(RecyclerView.this.getContext(), RecyclerView.sQuinticInterpolator);
        }

        public void a() {
            if (this.f) {
                this.g = true;
            } else {
                RecyclerView.this.removeCallbacks(this);
                c.h.l.p.a(RecyclerView.this, this);
            }
        }

        public void a(int i, int i2, int i3, Interpolator interpolator) {
            int iRound;
            if (i3 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i);
                int iAbs2 = Math.abs(i2);
                boolean z = iAbs > iAbs2;
                int iSqrt = (int) Math.sqrt(0);
                int iSqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
                RecyclerView recyclerView = RecyclerView.this;
                int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
                int i4 = width / 2;
                float f = width;
                float f2 = i4;
                float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                if (iSqrt > 0) {
                    iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
                } else {
                    if (!z) {
                        iAbs = iAbs2;
                    }
                    iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
                }
                i3 = Math.min(iRound, RecyclerView.MAX_SCROLL_DURATION);
            }
            int i5 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.f353e != interpolator) {
                this.f353e = interpolator;
                this.f352d = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f351c = 0;
            this.f350b = 0;
            RecyclerView.this.setScrollState(2);
            this.f352d.startScroll(0, 0, i, i2, i5);
            if (Build.VERSION.SDK_INT < 23) {
                this.f352d.computeScrollOffset();
            }
            a();
        }

        public void b() {
            RecyclerView.this.removeCallbacks(this);
            this.f352d.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mLayout == null) {
                b();
                return;
            }
            this.g = false;
            this.f = true;
            recyclerView.consumePendingUpdateOperations();
            OverScroller overScroller = this.f352d;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i4 = currX - this.f350b;
                int i5 = currY - this.f351c;
                this.f350b = currX;
                this.f351c = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.dispatchNestedPreScroll(i4, i5, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.mReusableIntPair;
                    i4 -= iArr2[0];
                    i5 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.considerReleasingGlowsOnScroll(i4, i5);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.mAdapter != null) {
                    int[] iArr3 = recyclerView3.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.scrollStep(i4, i5, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.mReusableIntPair;
                    i2 = iArr4[0];
                    i = iArr4[1];
                    i4 -= i2;
                    i5 -= i;
                    z zVar = recyclerView4.mLayout.g;
                    if (zVar != null && !zVar.f385d && zVar.f386e) {
                        int iA = recyclerView4.mState.a();
                        if (iA == 0) {
                            zVar.b();
                        } else {
                            if (zVar.a >= iA) {
                                zVar.a = iA - 1;
                            }
                            zVar.a(i2, i);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.mItemDecorations.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.mReusableIntPair;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.dispatchNestedScroll(i2, i, i4, i5, null, 1, iArr5);
                int[] iArr6 = RecyclerView.this.mReusableIntPair;
                int i6 = i4 - iArr6[0];
                int i7 = i5 - iArr6[1];
                if (i2 != 0 || i != 0) {
                    RecyclerView.this.dispatchOnScrolled(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i6 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i7 != 0));
                z zVar2 = RecyclerView.this.mLayout.g;
                if ((zVar2 != null && zVar2.f385d) || !z) {
                    a();
                    RecyclerView recyclerView6 = RecyclerView.this;
                    c.s.d.m mVar = recyclerView6.mGapWorker;
                    if (mVar != null) {
                        mVar.a(recyclerView6, i2, i);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i6 < 0) {
                            i3 = -currVelocity;
                        } else {
                            i3 = i6 > 0 ? currVelocity : 0;
                        }
                        if (i7 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i7 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.absorbGlows(i3, currVelocity);
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                        c.s.d.m.b bVar = RecyclerView.this.mPrefetchRegistry;
                        int[] iArr7 = bVar.f1425c;
                        if (iArr7 != null) {
                            Arrays.fill(iArr7, -1);
                        }
                        bVar.f1426d = 0;
                    }
                }
            }
            z zVar3 = RecyclerView.this.mLayout.g;
            if (zVar3 != null && zVar3.f385d) {
                zVar3.a(0, 0);
            }
            this.f = false;
            if (this.g) {
                RecyclerView.this.removeCallbacks(this);
                c.h.l.p.a(RecyclerView.this, this);
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.stopNestedScroll(1);
            }
        }
    }

    public class d implements c.s.d.z.b {
        public d() {
        }
    }

    public static abstract class d0 {
        public static final List<Object> s = Collections.emptyList();
        public final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<RecyclerView> f354b;
        public int j;
        public RecyclerView r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f355c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f356d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f357e = -1;
        public int f = -1;
        public int g = -1;
        public d0 h = null;
        public d0 i = null;
        public List<Object> k = null;
        public List<Object> l = null;
        public int m = 0;
        public v n = null;
        public boolean o = false;
        public int p = 0;
        public int q = -1;

        public d0(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.a = view;
        }

        public void a() {
            this.f356d = -1;
            this.g = -1;
        }

        public void a(int i) {
            this.j = i | this.j;
        }

        public void a(int i, int i2) {
            this.j = (i & i2) | (this.j & (i2 ^ (-1)));
        }

        public void a(int i, boolean z) {
            if (this.f356d == -1) {
                this.f356d = this.f355c;
            }
            if (this.g == -1) {
                this.g = this.f355c;
            }
            if (z) {
                this.g += i;
            }
            this.f355c += i;
            if (this.a.getLayoutParams() != null) {
                ((p) this.a.getLayoutParams()).f372c = true;
            }
        }

        public void a(Object obj) {
            if (obj == null) {
                a(1024);
                return;
            }
            if ((1024 & this.j) == 0) {
                if (this.k == null) {
                    ArrayList arrayList = new ArrayList();
                    this.k = arrayList;
                    this.l = Collections.unmodifiableList(arrayList);
                }
                this.k.add(obj);
            }
        }

        public final void a(boolean z) {
            int i;
            int i2 = this.m;
            int i3 = z ? i2 - 1 : i2 + 1;
            this.m = i3;
            if (i3 < 0) {
                this.m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i3 == 1) {
                i = this.j | 16;
            } else if (!z || this.m != 0) {
                return;
            } else {
                i = this.j & (-17);
            }
            this.j = i;
        }

        public void b() {
            this.j &= -33;
        }

        public boolean b(int i) {
            return (i & this.j) != 0;
        }

        public final int c() {
            RecyclerView recyclerView = this.r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.getAdapterPositionFor(this);
        }

        public final int d() {
            int i = this.g;
            return i == -1 ? this.f355c : i;
        }

        public List<Object> e() {
            if ((this.j & 1024) != 0) {
                return s;
            }
            List<Object> list = this.k;
            return (list == null || list.size() == 0) ? s : this.l;
        }

        public boolean f() {
            return (this.a.getParent() == null || this.a.getParent() == this.r) ? false : true;
        }

        public boolean g() {
            return (this.j & 1) != 0;
        }

        public boolean h() {
            return (this.j & 4) != 0;
        }

        public final boolean i() {
            return (this.j & 16) == 0 && !c.h.l.p.w(this.a);
        }

        public boolean j() {
            return (this.j & 8) != 0;
        }

        public boolean k() {
            return this.n != null;
        }

        public boolean l() {
            return (this.j & 256) != 0;
        }

        public boolean m() {
            return (this.j & 2) != 0;
        }

        public boolean n() {
            return (this.j & 2) != 0;
        }

        public void o() {
            this.j = 0;
            this.f355c = -1;
            this.f356d = -1;
            this.f357e = -1L;
            this.g = -1;
            this.m = 0;
            this.h = null;
            this.i = null;
            List<Object> list = this.k;
            if (list != null) {
                list.clear();
            }
            this.j &= -1025;
            this.p = 0;
            this.q = -1;
            RecyclerView.clearNestedRecyclerViewIfNotNested(this);
        }

        public boolean p() {
            return (this.j & 128) != 0;
        }

        public boolean q() {
            return (this.j & 32) != 0;
        }

        public String toString() {
            StringBuilder sbA = d.a.a.a.a.a(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
            sbA.append(Integer.toHexString(hashCode()));
            sbA.append(" position=");
            sbA.append(this.f355c);
            sbA.append(" id=");
            sbA.append(this.f357e);
            sbA.append(", oldPos=");
            sbA.append(this.f356d);
            sbA.append(", pLpos:");
            sbA.append(this.g);
            StringBuilder sb = new StringBuilder(sbA.toString());
            if (k()) {
                sb.append(" scrap ");
                sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (h()) {
                sb.append(" invalid");
            }
            if (!g()) {
                sb.append(" unbound");
            }
            if (n()) {
                sb.append(" update");
            }
            if (j()) {
                sb.append(" removed");
            }
            if (p()) {
                sb.append(" ignored");
            }
            if (l()) {
                sb.append(" tmpDetached");
            }
            if (!i()) {
                StringBuilder sbA2 = d.a.a.a.a.a(" not recyclable(");
                sbA2.append(this.m);
                sbA2.append(")");
                sb.append(sbA2.toString());
            }
            if ((this.j & 512) != 0 || h()) {
                sb.append(" undefined adapter position");
            }
            if (this.a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    public class e implements c.s.d.b.InterfaceC0044b {
        public e() {
        }

        public int a() {
            return RecyclerView.this.getChildCount();
        }

        public View a(int i) {
            return RecyclerView.this.getChildAt(i);
        }

        public void b(int i) {
            View childAt = RecyclerView.this.getChildAt(i);
            if (childAt != null) {
                RecyclerView.this.dispatchChildDetached(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i);
        }
    }

    public class f implements c.s.d.a.InterfaceC0043a {
        public f() {
        }

        public d0 a(int i) {
            d0 d0VarFindViewHolderForPosition = RecyclerView.this.findViewHolderForPosition(i, true);
            if (d0VarFindViewHolderForPosition == null || RecyclerView.this.mChildHelper.c(d0VarFindViewHolderForPosition.a)) {
                return null;
            }
            return d0VarFindViewHolderForPosition;
        }

        public void a(int i, int i2, Object obj) {
            RecyclerView.this.viewRangeUpdate(i, i2, obj);
            RecyclerView.this.mItemsChanged = true;
        }

        public void a(c.s.d.a.b bVar) {
            int i = bVar.a;
            if (i == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mLayout.a(recyclerView, bVar.f1378b, bVar.f1380d);
                return;
            }
            if (i == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.mLayout.b(recyclerView2, bVar.f1378b, bVar.f1380d);
            } else if (i == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.mLayout.a(recyclerView3, bVar.f1378b, bVar.f1380d, bVar.f1379c);
            } else {
                if (i != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.mLayout.a(recyclerView4, bVar.f1378b, bVar.f1380d, 1);
            }
        }
    }

    public static abstract class g<VH extends d0> {
        public final h a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f358b = false;

        public abstract int a();

        public long a(int i) {
            return -1L;
        }

        public abstract VH a(ViewGroup viewGroup, int i);

        public void a(VH vh) {
        }

        public abstract void a(VH vh, int i);

        public void a(boolean z) {
            if (this.a.a()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f358b = z;
        }

        public int b(int i) {
            return 0;
        }
    }

    public static class h extends Observable<i> {
        public void a(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                x xVar = (x) ((i) ((Observable) this).mObservers.get(size));
                RecyclerView.this.assertNotInLayoutOrScroll(null);
                c.s.d.a aVar = RecyclerView.this.mAdapterHelper;
                if (aVar == null) {
                    throw null;
                }
                boolean z = false;
                if (i2 >= 1) {
                    aVar.f1374b.add(aVar.a(4, i, i2, obj));
                    aVar.g |= 4;
                    if (aVar.f1374b.size() == 1) {
                        z = true;
                    }
                }
                if (z) {
                    xVar.a();
                }
            }
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                x xVar = (x) ((i) ((Observable) this).mObservers.get(size));
                RecyclerView.this.assertNotInLayoutOrScroll(null);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mState.f = true;
                recyclerView.processDataSetCompletelyChanged(true);
                if (!RecyclerView.this.mAdapterHelper.c()) {
                    RecyclerView.this.requestLayout();
                }
            }
        }
    }

    public static abstract class i {
    }

    public interface j {
        int a(int i, int i2);
    }

    public static class k {
        public EdgeEffect a(RecyclerView recyclerView) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class l {
        public b a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f359b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f360c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f361d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f362e = 250;
        public long f = 250;

        public interface a {
            void a();
        }

        public interface b {
        }

        public static class c {
            public int a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f363b;
        }

        public static int d(d0 d0Var) {
            int i = d0Var.j & 14;
            if (d0Var.h()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int i2 = d0Var.f356d;
            int iC = d0Var.c();
            return (i2 == -1 || iC == -1 || i2 == iC) ? i : i | 2048;
        }

        public final void a() {
            int size = this.f359b.size();
            for (int i = 0; i < size; i++) {
                this.f359b.get(i).a();
            }
            this.f359b.clear();
        }

        public final void a(d0 d0Var) {
            b bVar = this.a;
            if (bVar != null) {
                m mVar = (m) bVar;
                if (mVar == null) {
                    throw null;
                }
                d0Var.a(true);
                if (d0Var.h != null && d0Var.i == null) {
                    d0Var.h = null;
                }
                d0Var.i = null;
                if (((d0Var.j & 16) != 0) || RecyclerView.this.removeAnimatingView(d0Var.a) || !d0Var.l()) {
                    return;
                }
                RecyclerView.this.removeDetachedView(d0Var.a, false);
            }
        }

        public abstract boolean a(d0 d0Var, d0 d0Var2, c cVar, c cVar2);

        public boolean a(d0 d0Var, List<Object> list) {
            return !((c.s.d.v) this).g || d0Var.h();
        }

        public abstract void b();

        public abstract void b(d0 d0Var);

        public c c(d0 d0Var) {
            c cVar = new c();
            View view = d0Var.a;
            cVar.a = view.getLeft();
            cVar.f363b = view.getTop();
            view.getRight();
            view.getBottom();
            return cVar;
        }

        public abstract boolean c();
    }

    public class m implements l.b {
        public m() {
        }
    }

    public static abstract class n {
        public void a(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
        }

        public void a(Rect rect, View view, RecyclerView recyclerView, a0 a0Var) {
            ((p) view.getLayoutParams()).b();
            rect.set(0, 0, 0, 0);
        }

        public void b(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
        }
    }

    public static abstract class o {
        public c.s.d.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f364b;
        public z g;
        public int m;
        public boolean n;
        public int o;
        public int p;
        public int q;
        public int r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c.s.d.y.b f365c = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c.s.d.y.b f366d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c.s.d.y f367e = new c.s.d.y(this.f365c);
        public c.s.d.y f = new c.s.d.y(this.f366d);
        public boolean h = false;
        public boolean i = false;
        public boolean j = false;
        public boolean k = true;
        public boolean l = true;

        public class a implements c.s.d.y.b {
            public a() {
            }

            @Override // c.s.d.y.b
            public int a() {
                o oVar = o.this;
                return oVar.q - oVar.l();
            }

            @Override // c.s.d.y.b
            public int a(View view) {
                return o.this.h(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).rightMargin;
            }

            @Override // c.s.d.y.b
            public View a(int i) {
                return o.this.c(i);
            }

            @Override // c.s.d.y.b
            public int b() {
                return o.this.k();
            }

            @Override // c.s.d.y.b
            public int b(View view) {
                return o.this.e(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).leftMargin;
            }
        }

        public class b implements c.s.d.y.b {
            public b() {
            }

            @Override // c.s.d.y.b
            public int a() {
                o oVar = o.this;
                return oVar.r - oVar.j();
            }

            @Override // c.s.d.y.b
            public int a(View view) {
                return o.this.d(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).bottomMargin;
            }

            @Override // c.s.d.y.b
            public View a(int i) {
                return o.this.c(i);
            }

            @Override // c.s.d.y.b
            public int b() {
                return o.this.m();
            }

            @Override // c.s.d.y.b
            public int b(View view) {
                return o.this.i(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).topMargin;
            }
        }

        public interface c {
        }

        public static class d {
            public int a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f368b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f369c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f370d;
        }

        public static int a(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* JADX WARN: Code duplicated, block: B:12:0x001c  */
        /* JADX WARN: Code duplicated, block: B:21:0x002f  */
        public static int a(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 >= 0) {
                    i2 = 1073741824;
                } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            } else if (i4 >= 0) {
                i2 = 1073741824;
            } else {
                if (i4 != -1) {
                    if (i4 == -2) {
                        i2 = (i2 == Integer.MIN_VALUE || i2 == 1073741824) ? RecyclerView.UNDEFINED_DURATION : 0;
                    } else {
                        i2 = 0;
                        i4 = 0;
                    }
                }
                i4 = iMax;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        public static d a(Context context, AttributeSet attributeSet, int i, int i2) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.s.c.RecyclerView, i, i2);
            dVar.a = typedArrayObtainStyledAttributes.getInt(c.s.c.RecyclerView_android_orientation, 1);
            dVar.f368b = typedArrayObtainStyledAttributes.getInt(c.s.c.RecyclerView_spanCount, 1);
            dVar.f369c = typedArrayObtainStyledAttributes.getBoolean(c.s.c.RecyclerView_reverseLayout, false);
            dVar.f370d = typedArrayObtainStyledAttributes.getBoolean(c.s.c.RecyclerView_stackFromEnd, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static boolean b(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public int a(int i, v vVar, a0 a0Var) {
            return 0;
        }

        public int a(a0 a0Var) {
            return 0;
        }

        public int a(v vVar, a0 a0Var) {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView == null || recyclerView.mAdapter == null || !a()) {
                return 1;
            }
            return this.f364b.mAdapter.a();
        }

        public View a(View view, int i) {
            return null;
        }

        public View a(View view, int i, v vVar, a0 a0Var) {
            return null;
        }

        public p a(Context context, AttributeSet attributeSet) {
            return new p(context, attributeSet);
        }

        public p a(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof p) {
                return new p((p) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new p((ViewGroup.MarginLayoutParams) layoutParams) : new p(layoutParams);
        }

        public void a(int i, int i2) {
            this.q = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.o = mode;
            if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                this.q = 0;
            }
            this.r = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.p = mode2;
            if (mode2 != 0 || RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                return;
            }
            this.r = 0;
        }

        public void a(int i, int i2, a0 a0Var, c cVar) {
        }

        public void a(int i, c cVar) {
        }

        public void a(int i, v vVar) {
            View viewC = c(i);
            g(i);
            vVar.a(viewC);
        }

        public void a(Rect rect, int i, int i2) {
            int iL = l() + k() + rect.width();
            int iJ = j() + m() + rect.height();
            this.f364b.setMeasuredDimension(a(i, iL, i()), a(i2, iJ, h()));
        }

        public void a(Parcelable parcelable) {
        }

        public void a(View view) {
            a(view, -1, true);
        }

        public void a(View view, int i, int i2, int i3, int i4) {
            p pVar = (p) view.getLayoutParams();
            Rect rect = pVar.f371b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) pVar).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) pVar).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) pVar).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
        }

        public final void a(View view, int i, boolean z) {
            d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (z || childViewHolderInt.j()) {
                this.f364b.mViewInfoStore.a(childViewHolderInt);
            } else {
                this.f364b.mViewInfoStore.c(childViewHolderInt);
            }
            p pVar = (p) view.getLayoutParams();
            if (childViewHolderInt.q() || childViewHolderInt.k()) {
                if (childViewHolderInt.k()) {
                    childViewHolderInt.n.b(childViewHolderInt);
                } else {
                    childViewHolderInt.b();
                }
                this.a.a(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f364b) {
                int iB = this.a.b(view);
                if (i == -1) {
                    i = this.a.a();
                }
                if (iB == -1) {
                    StringBuilder sbA = d.a.a.a.a.a("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                    sbA.append(this.f364b.indexOfChild(view));
                    throw new IllegalStateException(d.a.a.a.a.a(this.f364b, sbA));
                }
                if (iB != i) {
                    o oVar = this.f364b.mLayout;
                    View viewC = oVar.c(iB);
                    if (viewC == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + oVar.f364b.toString());
                    }
                    oVar.c(iB);
                    oVar.a.a(iB);
                    p pVar2 = (p) viewC.getLayoutParams();
                    d0 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(viewC);
                    if (childViewHolderInt2.j()) {
                        oVar.f364b.mViewInfoStore.a(childViewHolderInt2);
                    } else {
                        oVar.f364b.mViewInfoStore.c(childViewHolderInt2);
                    }
                    oVar.a.a(viewC, i, pVar2, childViewHolderInt2.j());
                }
            } else {
                this.a.a(view, i, false);
                pVar.f372c = true;
                z zVar = this.g;
                if (zVar != null && zVar.f386e && zVar.f383b.getChildLayoutPosition(view) == zVar.a) {
                    zVar.f = view;
                }
            }
            if (pVar.f373d) {
                childViewHolderInt.a.invalidate();
                pVar.f373d = false;
            }
        }

        public void a(View view, Rect rect) {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.getItemDecorInsetsForChild(view));
            }
        }

        public void a(View view, v vVar) {
            a(vVar, this.a.b(view), view);
        }

        public void a(View view, c.h.l.z.b bVar) {
            d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt == null || childViewHolderInt.j() || this.a.c(childViewHolderInt.a)) {
                return;
            }
            RecyclerView recyclerView = this.f364b;
            a(recyclerView.mRecycler, recyclerView.mState, view, bVar);
        }

        public void a(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((p) view.getLayoutParams()).f371b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f364b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f364b.mTempRectF;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void a(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f364b;
            v vVar = recyclerView.mRecycler;
            a0 a0Var = recyclerView.mState;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.f364b.canScrollVertically(-1) && !this.f364b.canScrollHorizontally(-1) && !this.f364b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            g gVar = this.f364b.mAdapter;
            if (gVar != null) {
                accessibilityEvent.setItemCount(gVar.a());
            }
        }

        public void a(g gVar, g gVar2) {
        }

        public void a(v vVar) {
            for (int iD = d() - 1; iD >= 0; iD--) {
                a(vVar, iD, c(iD));
            }
        }

        public final void a(v vVar, int i, View view) {
            d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.p()) {
                return;
            }
            if (childViewHolderInt.h() && !childViewHolderInt.j() && !this.f364b.mAdapter.f358b) {
                g(i);
                vVar.a(childViewHolderInt);
            } else {
                c(i);
                this.a.a(i);
                vVar.b(view);
                this.f364b.mViewInfoStore.c(childViewHolderInt);
            }
        }

        public void a(v vVar, a0 a0Var, int i, int i2) {
            this.f364b.defaultOnMeasure(i, i2);
        }

        public void a(v vVar, a0 a0Var, View view, c.h.l.z.b bVar) {
            bVar.b(c.h.l.z.b.c.a(b() ? j(view) : 0, 1, a() ? j(view) : 0, 1, false, false));
        }

        public void a(v vVar, a0 a0Var, c.h.l.z.b bVar) {
            if (this.f364b.canScrollVertically(-1) || this.f364b.canScrollHorizontally(-1)) {
                bVar.a.addAction(ProgressReportingInputStream.NOTIFICATION_THRESHOLD);
                bVar.a.setScrollable(true);
            }
            if (this.f364b.canScrollVertically(1) || this.f364b.canScrollHorizontally(1)) {
                bVar.a.addAction(4096);
                bVar.a.setScrollable(true);
            }
            bVar.a(c.h.l.z.b.C0028b.a(b(vVar, a0Var), a(vVar, a0Var), false, 0));
        }

        public void a(z zVar) {
            z zVar2 = this.g;
            if (zVar2 != null && zVar != zVar2 && zVar2.f386e) {
                zVar2.b();
            }
            this.g = zVar;
            RecyclerView recyclerView = this.f364b;
            if (zVar == null) {
                throw null;
            }
            recyclerView.mViewFlinger.b();
            if (zVar.h) {
                StringBuilder sbA = d.a.a.a.a.a("An instance of ");
                sbA.append(zVar.getClass().getSimpleName());
                sbA.append(" was started more than once. Each instance of");
                sbA.append(zVar.getClass().getSimpleName());
                sbA.append(" is intended to only be used once. You should create a new instance for each use.");
                Log.w(RecyclerView.TAG, sbA.toString());
            }
            zVar.f383b = recyclerView;
            zVar.f384c = this;
            int i = zVar.a;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.mState.a = i;
            zVar.f386e = true;
            zVar.f385d = true;
            zVar.f = zVar.b(i);
            zVar.f383b.mViewFlinger.a();
            zVar.h = true;
        }

        public void a(RecyclerView recyclerView) {
        }

        public void a(RecyclerView recyclerView, int i, int i2) {
        }

        public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
            c(recyclerView, i, i2);
        }

        public void a(RecyclerView recyclerView, a0 a0Var, int i) {
            Log.e(RecyclerView.TAG, "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void a(RecyclerView recyclerView, v vVar) {
        }

        public void a(String str) {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView != null) {
                recyclerView.assertNotInLayoutOrScroll(str);
            }
        }

        public boolean a() {
            return false;
        }

        public boolean a(View view, int i, int i2, p pVar) {
            return (!view.isLayoutRequested() && this.k && b(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) pVar).width) && b(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public boolean a(p pVar) {
            return pVar != null;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0069 A[PHI: r8
          0x0069: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:22:0x0058, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean a(v vVar, a0 a0Var, int i, Bundle bundle) {
            int iM;
            int iK;
            int i2;
            int i3;
            RecyclerView recyclerView = this.f364b;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                iM = recyclerView.canScrollVertically(1) ? (this.r - m()) - j() : 0;
                if (this.f364b.canScrollHorizontally(1)) {
                    iK = (this.q - k()) - l();
                    i2 = iM;
                    i3 = iK;
                } else {
                    i2 = iM;
                    i3 = 0;
                }
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                iM = recyclerView.canScrollVertically(-1) ? -((this.r - m()) - j()) : 0;
                if (this.f364b.canScrollHorizontally(-1)) {
                    iK = -((this.q - k()) - l());
                    i2 = iM;
                    i3 = iK;
                } else {
                    i2 = iM;
                    i3 = 0;
                }
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.f364b.smoothScrollBy(i3, i2, null, RecyclerView.UNDEFINED_DURATION, true);
            return true;
        }

        public boolean a(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return a(recyclerView, view, rect, z, false);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x007e  */
        /* JADX WARN: Code duplicated, block: B:30:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
        public boolean a(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            boolean z3;
            int[] iArr = new int[2];
            int iK = k();
            int iM = m();
            int iL = this.q - l();
            int iJ = this.r - j();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iK;
            int iMin = Math.min(0, i);
            int i2 = top - iM;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iL;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iJ);
            if (g() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            int i4 = iArr[0];
            int i5 = iArr[1];
            if (z2) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild == null) {
                    z3 = false;
                } else {
                    int iK2 = k();
                    int iM2 = m();
                    int iL2 = this.q - l();
                    int iJ2 = this.r - j();
                    Rect rect2 = this.f364b.mTempRect;
                    b(focusedChild, rect2);
                    if (rect2.left - i4 >= iL2 || rect2.right - i4 <= iK2 || rect2.top - i5 >= iJ2 || rect2.bottom - i5 <= iM2) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                }
                if (z3) {
                    if (i4 == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(i4, i5);
                    } else {
                        recyclerView.smoothScrollBy(i4, i5);
                    }
                    return true;
                }
            } else if (i4 == 0 || i5 != 0) {
                if (z) {
                    recyclerView.scrollBy(i4, i5);
                } else {
                    recyclerView.smoothScrollBy(i4, i5);
                }
                return true;
            }
            return false;
        }

        @Deprecated
        public boolean a(RecyclerView recyclerView, View view, View view2) {
            return p() || recyclerView.isComputingLayout();
        }

        public boolean a(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        public int b(int i, v vVar, a0 a0Var) {
            return 0;
        }

        public int b(a0 a0Var) {
            return 0;
        }

        public int b(v vVar, a0 a0Var) {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView == null || recyclerView.mAdapter == null || !b()) {
                return 1;
            }
            return this.f364b.mAdapter.a();
        }

        public View b(int i) {
            int iD = d();
            for (int i2 = 0; i2 < iD; i2++) {
                View viewC = c(i2);
                d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewC);
                if (childViewHolderInt != null && childViewHolderInt.d() == i && !childViewHolderInt.p() && (this.f364b.mState.g || !childViewHolderInt.j())) {
                    return viewC;
                }
            }
            return null;
        }

        public void b(int i, int i2) {
            int iD = d();
            if (iD == 0) {
                this.f364b.defaultOnMeasure(i, i2);
                return;
            }
            int i3 = RecyclerView.UNDEFINED_DURATION;
            int i4 = RecyclerView.UNDEFINED_DURATION;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iD; i7++) {
                View viewC = c(i7);
                Rect rect = this.f364b.mTempRect;
                b(viewC, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.f364b.mTempRect.set(i5, i6, i3, i4);
            a(this.f364b.mTempRect, i, i2);
        }

        public void b(View view) {
            a(view, -1, false);
        }

        public void b(View view, Rect rect) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        }

        public void b(View view, v vVar) {
            c.s.d.b bVar = this.a;
            int iIndexOfChild = RecyclerView.this.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (bVar.f1381b.d(iIndexOfChild)) {
                    bVar.d(view);
                }
                ((e) bVar.a).b(iIndexOfChild);
            }
            vVar.a(view);
        }

        public void b(v vVar) {
            for (int iD = d() - 1; iD >= 0; iD--) {
                if (!RecyclerView.getChildViewHolderInt(c(iD)).p()) {
                    a(iD, vVar);
                }
            }
        }

        public void b(RecyclerView recyclerView) {
            a(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
        }

        public boolean b() {
            return false;
        }

        public boolean b(View view, int i, int i2, p pVar) {
            return (this.k && b(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) pVar).width) && b(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public int c(a0 a0Var) {
            return 0;
        }

        public View c(int i) {
            c.s.d.b bVar = this.a;
            if (bVar == null) {
                return null;
            }
            return ((e) bVar.a).a(bVar.c(i));
        }

        public View c(View view) {
            View viewFindContainingItemView;
            RecyclerView recyclerView = this.f364b;
            if (recyclerView == null || (viewFindContainingItemView = recyclerView.findContainingItemView(view)) == null || this.a.f1382c.contains(viewFindContainingItemView)) {
                return null;
            }
            return viewFindContainingItemView;
        }

        public abstract p c();

        public void c(v vVar) {
            int size = vVar.a.size();
            for (int i = size - 1; i >= 0; i--) {
                View view = vVar.a.get(i).a;
                d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                if (!childViewHolderInt.p()) {
                    childViewHolderInt.a(false);
                    if (childViewHolderInt.l()) {
                        this.f364b.removeDetachedView(view, false);
                    }
                    l lVar = this.f364b.mItemAnimator;
                    if (lVar != null) {
                        lVar.b(childViewHolderInt);
                    }
                    childViewHolderInt.a(true);
                    d0 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                    childViewHolderInt2.n = null;
                    childViewHolderInt2.o = false;
                    childViewHolderInt2.b();
                    vVar.a(childViewHolderInt2);
                }
            }
            vVar.a.clear();
            ArrayList<d0> arrayList = vVar.f378b;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (size > 0) {
                this.f364b.invalidate();
            }
        }

        public void c(v vVar, a0 a0Var) {
            Log.e(RecyclerView.TAG, "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public void c(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f364b = null;
                this.a = null;
                height = 0;
                this.q = 0;
            } else {
                this.f364b = recyclerView;
                this.a = recyclerView.mChildHelper;
                this.q = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.r = height;
            this.o = 1073741824;
            this.p = 1073741824;
        }

        public void c(RecyclerView recyclerView, int i, int i2) {
        }

        public int d() {
            c.s.d.b bVar = this.a;
            if (bVar != null) {
                return bVar.a();
            }
            return 0;
        }

        public int d(View view) {
            return view.getBottom() + ((p) view.getLayoutParams()).f371b.bottom;
        }

        public int d(a0 a0Var) {
            return 0;
        }

        public void d(int i) {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView != null) {
                recyclerView.offsetChildrenHorizontal(i);
            }
        }

        public int e(View view) {
            return view.getLeft() - ((p) view.getLayoutParams()).f371b.left;
        }

        public int e(a0 a0Var) {
            return 0;
        }

        public View e() {
            View focusedChild;
            RecyclerView recyclerView = this.f364b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.a.f1382c.contains(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void e(int i) {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView != null) {
                recyclerView.offsetChildrenVertical(i);
            }
        }

        public int f() {
            RecyclerView recyclerView = this.f364b;
            g adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.a();
            }
            return 0;
        }

        public int f(View view) {
            Rect rect = ((p) view.getLayoutParams()).f371b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int f(a0 a0Var) {
            return 0;
        }

        public void f(int i) {
        }

        public int g() {
            return c.h.l.p.l(this.f364b);
        }

        public int g(View view) {
            Rect rect = ((p) view.getLayoutParams()).f371b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void g(int i) {
            c.s.d.b bVar;
            int iC;
            View viewA;
            if (c(i) == null || (viewA = ((e) bVar.a).a((iC = (bVar = this.a).c(i)))) == null) {
                return;
            }
            if (bVar.f1381b.d(iC)) {
                bVar.d(viewA);
            }
            ((e) bVar.a).b(iC);
        }

        public void g(a0 a0Var) {
        }

        public int h() {
            return c.h.l.p.m(this.f364b);
        }

        public int h(View view) {
            return view.getRight() + ((p) view.getLayoutParams()).f371b.right;
        }

        public void h(int i) {
        }

        public int i() {
            return c.h.l.p.n(this.f364b);
        }

        public int i(View view) {
            return view.getTop() - ((p) view.getLayoutParams()).f371b.top;
        }

        public int j() {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int j(View view) {
            return ((p) view.getLayoutParams()).b();
        }

        public int k() {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int l() {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int m() {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public boolean n() {
            RecyclerView recyclerView = this.f364b;
            return recyclerView != null && recyclerView.hasFocus();
        }

        public boolean o() {
            return this.j;
        }

        public boolean p() {
            z zVar = this.g;
            return zVar != null && zVar.f386e;
        }

        public Parcelable q() {
            return null;
        }

        public void r() {
            RecyclerView recyclerView = this.f364b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public boolean s() {
            return false;
        }

        public boolean t() {
            return false;
        }
    }

    public static class p extends ViewGroup.MarginLayoutParams {
        public d0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f373d;

        public p(int i, int i2) {
            super(i, i2);
            this.f371b = new Rect();
            this.f372c = true;
            this.f373d = false;
        }

        public p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f371b = new Rect();
            this.f372c = true;
            this.f373d = false;
        }

        public p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f371b = new Rect();
            this.f372c = true;
            this.f373d = false;
        }

        public p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f371b = new Rect();
            this.f372c = true;
            this.f373d = false;
        }

        public p(p pVar) {
            super((ViewGroup.LayoutParams) pVar);
            this.f371b = new Rect();
            this.f372c = true;
            this.f373d = false;
        }

        public int a() {
            return this.a.c();
        }

        public int b() {
            return this.a.d();
        }

        public boolean c() {
            return this.a.m();
        }

        public boolean d() {
            return this.a.j();
        }
    }

    public interface q {
        void a(View view);

        void b(View view);
    }

    public static abstract class r {
    }

    public interface s {
        void a(boolean z);

        boolean a(RecyclerView recyclerView, MotionEvent motionEvent);

        void b(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    public static abstract class t {
        public void a(RecyclerView recyclerView, int i) {
        }

        public void a(RecyclerView recyclerView, int i, int i2) {
        }
    }

    public static class u {
        public SparseArray<a> a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f374b = 0;

        public static class a {
            public final ArrayList<d0> a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f375b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f376c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f377d = 0;
        }

        public long a(long j, long j2) {
            if (j == 0) {
                return j2;
            }
            return (j2 / 4) + ((j / 4) * 3);
        }

        public final a a(int i) {
            a aVar = this.a.get(i);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.a.put(i, aVar2);
            return aVar2;
        }
    }

    public final class v {
        public final ArrayList<d0> a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<d0> f378b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<d0> f379c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<d0> f380d = Collections.unmodifiableList(this.a);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f381e = 2;
        public int f = 2;
        public u g;

        public v() {
        }

        public int a(int i) {
            if (i >= 0 && i < RecyclerView.this.mState.a()) {
                RecyclerView recyclerView = RecyclerView.this;
                return !recyclerView.mState.g ? i : recyclerView.mAdapterHelper.a(i, 0);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("invalid position ");
            sb.append(i);
            sb.append(". State item count is ");
            sb.append(RecyclerView.this.mState.a());
            throw new IndexOutOfBoundsException(d.a.a.a.a.a(RecyclerView.this, sb));
        }

        /* JADX WARN: Code duplicated, block: B:101:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:102:0x01c9  */
        /* JADX WARN: Code duplicated, block: B:104:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:116:0x0201  */
        /* JADX WARN: Code duplicated, block: B:119:0x0206 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:120:0x0208  */
        /* JADX WARN: Code duplicated, block: B:122:0x0212  */
        /* JADX WARN: Code duplicated, block: B:123:0x021f  */
        /* JADX WARN: Code duplicated, block: B:125:0x0225  */
        /* JADX WARN: Code duplicated, block: B:128:0x022d  */
        /* JADX WARN: Code duplicated, block: B:132:0x024a  */
        /* JADX WARN: Code duplicated, block: B:228:0x041f  */
        /* JADX WARN: Code duplicated, block: B:234:0x0445  */
        /* JADX WARN: Code duplicated, block: B:236:0x044b  */
        /* JADX WARN: Code duplicated, block: B:240:0x0457  */
        /* JADX WARN: Code duplicated, block: B:242:0x0472  */
        /* JADX WARN: Code duplicated, block: B:244:0x0480  */
        /* JADX WARN: Code duplicated, block: B:248:0x0488  */
        /* JADX WARN: Code duplicated, block: B:250:0x048b  */
        /* JADX WARN: Code duplicated, block: B:253:0x0494  */
        /* JADX WARN: Code duplicated, block: B:255:0x049a  */
        /* JADX WARN: Code duplicated, block: B:258:0x04b5  */
        /* JADX WARN: Code duplicated, block: B:261:0x04c8  */
        /* JADX WARN: Code duplicated, block: B:264:0x04ef  */
        /* JADX WARN: Code duplicated, block: B:266:0x04f8  */
        /* JADX WARN: Code duplicated, block: B:270:0x0502  */
        /* JADX WARN: Code duplicated, block: B:272:0x050a  */
        /* JADX WARN: Code duplicated, block: B:274:0x050f  */
        /* JADX WARN: Code duplicated, block: B:276:0x0515 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:278:0x051d  */
        /* JADX WARN: Code duplicated, block: B:282:0x0529  */
        /* JADX WARN: Code duplicated, block: B:286:0x0534  */
        /* JADX WARN: Code duplicated, block: B:287:0x053b  */
        /* JADX WARN: Code duplicated, block: B:289:0x0543  */
        /* JADX WARN: Code duplicated, block: B:291:0x0551  */
        /* JADX WARN: Code duplicated, block: B:294:0x0557 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:296:0x055b  */
        /* JADX WARN: Code duplicated, block: B:299:0x055f  */
        /* JADX WARN: Code duplicated, block: B:310:0x00c9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:316:0x0101 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:317:0x0100 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:321:0x01b9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:323:0x01b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x0086 A[EDGE_INSN: B:35:0x0086->B:36:0x0087 BREAK  A[LOOP:0: B:14:0x0028->B:20:0x0042]] */
        /* JADX WARN: Code duplicated, block: B:42:0x0090  */
        /* JADX WARN: Code duplicated, block: B:44:0x0099  */
        /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:61:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:72:0x0104  */
        /* JADX WARN: Code duplicated, block: B:74:0x0118  */
        /* JADX WARN: Code duplicated, block: B:76:0x0120  */
        /* JADX WARN: Code duplicated, block: B:78:0x0132 A[EDGE_INSN: B:78:0x0132->B:98:0x01ba BREAK  A[LOOP:1: B:43:0x0097->B:55:0x00c6]] */
        /* JADX WARN: Code duplicated, block: B:79:0x0143  */
        /* JADX WARN: Code duplicated, block: B:81:0x015c  */
        /* JADX WARN: Code duplicated, block: B:83:0x0173  */
        /* JADX WARN: Code duplicated, block: B:85:0x018a  */
        /* JADX WARN: Code duplicated, block: B:87:0x0193  */
        /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:99:0x01bc  */
        /* JADX WARN: Instruction removed from duplicated block: B:81:0x015c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:83:0x0173, please report this as an issue */
        public d0 a(int i, boolean z, long j) {
            d0 childViewHolderInt;
            boolean z2;
            int iA;
            int i2;
            long nanoTime;
            g gVar;
            List<Object> list;
            ViewGroup.LayoutParams layoutParams;
            View view;
            c.s.d.u uVar;
            c.h.l.a aVarA;
            c.s.d.u.a aVar;
            c.h.l.a aVarB;
            long j2;
            boolean z3;
            boolean z4;
            ViewGroup.LayoutParams layoutParams2;
            p pVar;
            ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
            boolean z5;
            int iA2;
            RecyclerView recyclerViewFindNestedRecyclerView;
            d0 d0VarRemove;
            int size;
            int i3;
            int size2;
            int i4;
            d0 d0Var;
            c.s.d.b bVar;
            int size3;
            int i5;
            View view2;
            c.s.d.b bVar2;
            int iIndexOfChild;
            int iB;
            d0 childViewHolderInt2;
            int i6;
            boolean z6;
            int size4;
            int iA3;
            if (i < 0 || i >= RecyclerView.this.mState.a()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Invalid item position ");
                sb.append(i);
                sb.append("(");
                sb.append(i);
                sb.append("). Item count:");
                sb.append(RecyclerView.this.mState.a());
                throw new IndexOutOfBoundsException(d.a.a.a.a.a(RecyclerView.this, sb));
            }
            if (RecyclerView.this.mState.g) {
                ArrayList<d0> arrayList = this.f378b;
                if (arrayList != null && (size4 = arrayList.size()) != 0) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size4) {
                            RecyclerView recyclerView = RecyclerView.this;
                            if (recyclerView.mAdapter.f358b && (iA3 = recyclerView.mAdapterHelper.a(i, 0)) > 0 && iA3 < RecyclerView.this.mAdapter.a()) {
                                long jA = RecyclerView.this.mAdapter.a(iA3);
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= size4) {
                                        childViewHolderInt = null;
                                        break;
                                    }
                                    d0 d0Var2 = this.f378b.get(i8);
                                    if (!d0Var2.q() && d0Var2.f357e == jA) {
                                        d0Var2.a(32);
                                        childViewHolderInt = d0Var2;
                                        break;
                                    }
                                    i8++;
                                }
                            } else {
                                childViewHolderInt = null;
                                break;
                            }
                        } else {
                            childViewHolderInt = this.f378b.get(i7);
                            if (!childViewHolderInt.q() && childViewHolderInt.d() == i) {
                                childViewHolderInt.a(32);
                                break;
                            }
                            i7++;
                        }
                    }
                } else {
                    childViewHolderInt = null;
                    break;
                }
                z2 = childViewHolderInt != null;
                if (childViewHolderInt == null) {
                    size = this.a.size();
                    i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            if (z) {
                                bVar = RecyclerView.this.mChildHelper;
                                size3 = bVar.f1382c.size();
                                i5 = 0;
                                while (true) {
                                    if (i5 < size3) {
                                        view2 = null;
                                        break;
                                    }
                                    view2 = bVar.f1382c.get(i5);
                                    if (((e) bVar.a) != null) {
                                        throw null;
                                    }
                                    childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view2);
                                    if (childViewHolderInt2.d() != i && !childViewHolderInt2.h() && !childViewHolderInt2.j()) {
                                        break;
                                    }
                                    i5++;
                                }
                                if (view2 != null) {
                                    size2 = this.f379c.size();
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < size2) {
                                            childViewHolderInt = null;
                                            break;
                                        }
                                        d0Var = this.f379c.get(i4);
                                        if (!d0Var.h() || d0Var.d() != i || d0Var.f()) {
                                            i4++;
                                        } else if (!z) {
                                            this.f379c.remove(i4);
                                        }
                                    }
                                } else {
                                    childViewHolderInt = RecyclerView.getChildViewHolderInt(view2);
                                    bVar2 = RecyclerView.this.mChildHelper;
                                    iIndexOfChild = RecyclerView.this.indexOfChild(view2);
                                    if (iIndexOfChild >= 0) {
                                        throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                                    }
                                    if (bVar2.f1381b.c(iIndexOfChild)) {
                                        throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                                    }
                                    bVar2.f1381b.a(iIndexOfChild);
                                    bVar2.d(view2);
                                    iB = RecyclerView.this.mChildHelper.b(view2);
                                    if (iB != -1) {
                                        RecyclerView.this.mChildHelper.a(iB);
                                        b(view2);
                                        childViewHolderInt.a(8224);
                                        break;
                                    }
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("layout index should not be -1 after unhiding a view:");
                                    sb2.append(childViewHolderInt);
                                    throw new IllegalStateException(d.a.a.a.a.a(RecyclerView.this, sb2));
                                }
                            } else {
                                size2 = this.f379c.size();
                                i4 = 0;
                                while (true) {
                                    if (i4 < size2) {
                                        childViewHolderInt = null;
                                        break;
                                    }
                                    d0Var = this.f379c.get(i4);
                                    if (!d0Var.h()) {
                                    }
                                    i4++;
                                }
                            }
                        } else {
                            d0Var = this.a.get(i3);
                            if (!d0Var.q() || d0Var.d() != i || d0Var.h() || (!RecyclerView.this.mState.g && d0Var.j())) {
                                i3++;
                            } else {
                                d0Var.a(32);
                            }
                        }
                        childViewHolderInt = d0Var;
                        break;
                    }
                    if (childViewHolderInt != null) {
                        if (childViewHolderInt.j()) {
                            z6 = RecyclerView.this.mState.g;
                        } else {
                            i6 = childViewHolderInt.f355c;
                            if (i6 >= 0 || i6 >= RecyclerView.this.mAdapter.a()) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Inconsistency detected. Invalid view holder adapter position");
                                sb3.append(childViewHolderInt);
                                throw new IndexOutOfBoundsException(d.a.a.a.a.a(RecyclerView.this, sb3));
                            }
                            RecyclerView recyclerView2 = RecyclerView.this;
                            if (recyclerView2.mState.g || recyclerView2.mAdapter.b(childViewHolderInt.f355c) == childViewHolderInt.f) {
                                g gVar2 = RecyclerView.this.mAdapter;
                                if (!gVar2.f358b || childViewHolderInt.f357e == gVar2.a(childViewHolderInt.f355c)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                            } else {
                                z6 = false;
                            }
                        }
                        if (z6) {
                            z2 = true;
                        } else {
                            if (!z) {
                                childViewHolderInt.a(4);
                                if (childViewHolderInt.k()) {
                                    RecyclerView.this.removeDetachedView(childViewHolderInt.a, false);
                                    childViewHolderInt.n.b(childViewHolderInt);
                                } else if (childViewHolderInt.q()) {
                                    childViewHolderInt.b();
                                }
                                a(childViewHolderInt);
                            }
                            childViewHolderInt = null;
                        }
                    }
                }
                if (childViewHolderInt == null) {
                    iA2 = RecyclerView.this.mAdapterHelper.a(i, 0);
                    if (iA2 >= 0 || iA2 >= RecyclerView.this.mAdapter.a()) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Inconsistency detected. Invalid item position ");
                        sb4.append(i);
                        sb4.append("(offset:");
                        sb4.append(iA2);
                        sb4.append(").state:");
                        sb4.append(RecyclerView.this.mState.a());
                        throw new IndexOutOfBoundsException(d.a.a.a.a.a(RecyclerView.this, sb4));
                    }
                    int iB2 = RecyclerView.this.mAdapter.b(iA2);
                    g gVar3 = RecyclerView.this.mAdapter;
                    if (gVar3.f358b) {
                        long jA2 = gVar3.a(iA2);
                        int size5 = this.a.size() - 1;
                        while (true) {
                            if (size5 < 0) {
                                int size6 = this.f379c.size() - 1;
                                while (true) {
                                    if (size6 >= 0) {
                                        childViewHolderInt = this.f379c.get(size6);
                                        if (childViewHolderInt.f357e == jA2 && !childViewHolderInt.f()) {
                                            if (iB2 == childViewHolderInt.f) {
                                                if (!z) {
                                                    this.f379c.remove(size6);
                                                    break;
                                                }
                                                break;
                                            }
                                            if (!z) {
                                                c(size6);
                                            }
                                        }
                                        size6--;
                                    }
                                    childViewHolderInt = null;
                                    break;
                                }
                            }
                            d0 d0Var3 = this.a.get(size5);
                            if (d0Var3.f357e == jA2 && !d0Var3.q()) {
                                if (iB2 == d0Var3.f) {
                                    d0Var3.a(32);
                                    if (d0Var3.j() && !RecyclerView.this.mState.g) {
                                        d0Var3.a(2, 14);
                                    }
                                    childViewHolderInt = d0Var3;
                                    break;
                                }
                                if (!z) {
                                    this.a.remove(size5);
                                    RecyclerView.this.removeDetachedView(d0Var3.a, false);
                                    d0 childViewHolderInt3 = RecyclerView.getChildViewHolderInt(d0Var3.a);
                                    childViewHolderInt3.n = null;
                                    childViewHolderInt3.o = false;
                                    childViewHolderInt3.b();
                                    a(childViewHolderInt3);
                                }
                            }
                            size5--;
                        }
                        if (childViewHolderInt != null) {
                            childViewHolderInt.f355c = iA2;
                            z2 = true;
                        }
                    }
                    if (childViewHolderInt == null) {
                        u.a aVar2 = b().a.get(iB2);
                        if (aVar2 != null && !aVar2.a.isEmpty()) {
                            ArrayList<d0> arrayList2 = aVar2.a;
                            int size7 = arrayList2.size() - 1;
                            while (true) {
                                if (size7 < 0) {
                                    d0VarRemove = null;
                                    break;
                                }
                                if (!arrayList2.get(size7).f()) {
                                    d0VarRemove = arrayList2.remove(size7);
                                    break;
                                }
                                size7--;
                            }
                        } else {
                            d0VarRemove = null;
                            break;
                        }
                        if (d0VarRemove != null) {
                            d0VarRemove.o();
                            if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                                View view3 = d0VarRemove.a;
                                if (view3 instanceof ViewGroup) {
                                    a((ViewGroup) view3, false);
                                }
                            }
                        }
                        childViewHolderInt = d0VarRemove;
                    }
                    if (childViewHolderInt == null) {
                        long nanoTime2 = RecyclerView.this.getNanoTime();
                        if (j != RecyclerView.FOREVER_NS) {
                            long j3 = this.g.a(iB2).f376c;
                            if (!(j3 == 0 || j3 + nanoTime2 < j)) {
                                return null;
                            }
                        }
                        RecyclerView recyclerView3 = RecyclerView.this;
                        g gVar4 = recyclerView3.mAdapter;
                        if (gVar4 == null) {
                            throw null;
                        }
                        try {
                            c.h.h.b.a(RecyclerView.TRACE_CREATE_VIEW_TAG);
                            d0 d0VarA = gVar4.a(recyclerView3, iB2);
                            if (d0VarA.a.getParent() != null) {
                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                            }
                            d0VarA.f = iB2;
                            c.h.h.b.a();
                            if (RecyclerView.ALLOW_THREAD_GAP_WORK && (recyclerViewFindNestedRecyclerView = RecyclerView.findNestedRecyclerView(d0VarA.a)) != null) {
                                d0VarA.f354b = new WeakReference<>(recyclerViewFindNestedRecyclerView);
                            }
                            long nanoTime3 = RecyclerView.this.getNanoTime();
                            u uVar2 = this.g;
                            long j4 = nanoTime3 - nanoTime2;
                            u.a aVarA2 = uVar2.a(iB2);
                            aVarA2.f376c = uVar2.a(aVarA2.f376c, j4);
                            childViewHolderInt = d0VarA;
                        } catch (Throwable th) {
                            c.h.h.b.a();
                            throw th;
                        }
                    }
                }
                if (z2 && !RecyclerView.this.mState.g && childViewHolderInt.b(ProgressReportingInputStream.NOTIFICATION_THRESHOLD)) {
                    childViewHolderInt.a(0, ProgressReportingInputStream.NOTIFICATION_THRESHOLD);
                    if (RecyclerView.this.mState.j) {
                        l.d(childViewHolderInt);
                        RecyclerView recyclerView4 = RecyclerView.this;
                        l lVar = recyclerView4.mItemAnimator;
                        a0 a0Var = recyclerView4.mState;
                        childViewHolderInt.e();
                        RecyclerView.this.recordAnimationInfoIfBouncedHiddenView(childViewHolderInt, lVar.c(childViewHolderInt));
                    }
                }
                if (RecyclerView.this.mState.g || !childViewHolderInt.g()) {
                    if (childViewHolderInt.g() || childViewHolderInt.n() || childViewHolderInt.h()) {
                        iA = RecyclerView.this.mAdapterHelper.a(i, 0);
                        RecyclerView recyclerView5 = RecyclerView.this;
                        childViewHolderInt.r = recyclerView5;
                        i2 = childViewHolderInt.f;
                        nanoTime = recyclerView5.getNanoTime();
                        if (j != RecyclerView.FOREVER_NS) {
                            j2 = this.g.a(i2).f377d;
                            if (j2 != 0 || j2 + nanoTime < j) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                            }
                        }
                        gVar = RecyclerView.this.mAdapter;
                        if (gVar == null) {
                            throw null;
                        }
                        childViewHolderInt.f355c = iA;
                        if (gVar.f358b) {
                            childViewHolderInt.f357e = gVar.a(iA);
                        }
                        childViewHolderInt.a(1, 519);
                        c.h.h.b.a(RecyclerView.TRACE_BIND_VIEW_TAG);
                        childViewHolderInt.e();
                        gVar.a(childViewHolderInt, iA);
                        list = childViewHolderInt.k;
                        if (list != null) {
                            list.clear();
                        }
                        childViewHolderInt.j &= -1025;
                        layoutParams = childViewHolderInt.a.getLayoutParams();
                        if (layoutParams instanceof p) {
                            ((p) layoutParams).f372c = true;
                        }
                        c.h.h.b.a();
                        long nanoTime4 = RecyclerView.this.getNanoTime();
                        u uVar3 = this.g;
                        long j5 = nanoTime4 - nanoTime;
                        u.a aVarA3 = uVar3.a(childViewHolderInt.f);
                        aVarA3.f377d = uVar3.a(aVarA3.f377d, j5);
                        if (RecyclerView.this.isAccessibilityEnabled()) {
                            view = childViewHolderInt.a;
                            if (c.h.l.p.j(view) == 0) {
                                c.h.l.p.h(view, 1);
                            }
                            uVar = RecyclerView.this.mAccessibilityDelegate;
                            if (uVar != null) {
                                aVarA = uVar.a();
                                if (aVarA instanceof c.s.d.u.a) {
                                    aVar = (c.s.d.u.a) aVarA;
                                    if (aVar == null) {
                                        throw null;
                                    }
                                    aVarB = c.h.l.p.b(view);
                                    if (aVarB != null && aVarB != aVar) {
                                        aVar.f1442e.put(view, aVarB);
                                    }
                                }
                                c.h.l.p.a(view, aVarA);
                            }
                        }
                        if (RecyclerView.this.mState.g) {
                            childViewHolderInt.g = i;
                        }
                    }
                    layoutParams2 = childViewHolderInt.a.getLayoutParams();
                    if (layoutParams2 != null) {
                        if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                            pVar = (p) layoutParams2;
                        } else {
                            layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams2);
                        }
                        pVar.a = childViewHolderInt;
                        if (z2 || !z4) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        pVar.f373d = z5;
                        return childViewHolderInt;
                    }
                    layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                    pVar = (p) layoutParamsGenerateLayoutParams;
                    childViewHolderInt.a.setLayoutParams(pVar);
                    pVar.a = childViewHolderInt;
                    if (z2) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    pVar.f373d = z5;
                    return childViewHolderInt;
                }
                childViewHolderInt.g = i;
                layoutParams2 = childViewHolderInt.a.getLayoutParams();
                if (layoutParams2 != null) {
                    if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                        layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams2);
                    } else {
                        pVar = (p) layoutParams2;
                    }
                    pVar.a = childViewHolderInt;
                    if (z2) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    pVar.f373d = z5;
                    return childViewHolderInt;
                }
                layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                pVar = (p) layoutParamsGenerateLayoutParams;
                childViewHolderInt.a.setLayoutParams(pVar);
                pVar.a = childViewHolderInt;
                if (z2) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                pVar.f373d = z5;
                return childViewHolderInt;
            }
            childViewHolderInt = null;
            if (childViewHolderInt == null) {
                size = this.a.size();
                i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        d0Var = this.a.get(i3);
                        if (d0Var.q()) {
                        }
                        i3++;
                    } else {
                        if (z) {
                            size2 = this.f379c.size();
                            i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    childViewHolderInt = null;
                                    break;
                                }
                                d0Var = this.f379c.get(i4);
                                if (!d0Var.h()) {
                                }
                                i4++;
                            }
                        } else {
                            bVar = RecyclerView.this.mChildHelper;
                            size3 = bVar.f1382c.size();
                            i5 = 0;
                            while (true) {
                                if (i5 < size3) {
                                    view2 = null;
                                    break;
                                }
                                view2 = bVar.f1382c.get(i5);
                                if (((e) bVar.a) != null) {
                                    throw null;
                                }
                                childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view2);
                                if (childViewHolderInt2.d() != i) {
                                }
                                i5++;
                            }
                            if (view2 != null) {
                                size2 = this.f379c.size();
                                i4 = 0;
                                while (true) {
                                    if (i4 < size2) {
                                        childViewHolderInt = null;
                                        break;
                                    }
                                    d0Var = this.f379c.get(i4);
                                    if (!d0Var.h()) {
                                    }
                                    i4++;
                                }
                            } else {
                                childViewHolderInt = RecyclerView.getChildViewHolderInt(view2);
                                bVar2 = RecyclerView.this.mChildHelper;
                                iIndexOfChild = RecyclerView.this.indexOfChild(view2);
                                if (iIndexOfChild >= 0) {
                                    throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                                }
                                if (bVar2.f1381b.c(iIndexOfChild)) {
                                    throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                                }
                                bVar2.f1381b.a(iIndexOfChild);
                                bVar2.d(view2);
                                iB = RecyclerView.this.mChildHelper.b(view2);
                                if (iB != -1) {
                                    RecyclerView.this.mChildHelper.a(iB);
                                    b(view2);
                                    childViewHolderInt.a(8224);
                                    break;
                                }
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("layout index should not be -1 after unhiding a view:");
                                sb5.append(childViewHolderInt);
                                throw new IllegalStateException(d.a.a.a.a.a(RecyclerView.this, sb5));
                            }
                        }
                        if (childViewHolderInt != null) {
                            if (childViewHolderInt.j()) {
                                i6 = childViewHolderInt.f355c;
                                if (i6 >= 0) {
                                }
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append("Inconsistency detected. Invalid view holder adapter position");
                                sb6.append(childViewHolderInt);
                                throw new IndexOutOfBoundsException(d.a.a.a.a.a(RecyclerView.this, sb6));
                            }
                            z6 = RecyclerView.this.mState.g;
                            if (z6) {
                                if (!z) {
                                    childViewHolderInt.a(4);
                                    if (childViewHolderInt.k()) {
                                        RecyclerView.this.removeDetachedView(childViewHolderInt.a, false);
                                        childViewHolderInt.n.b(childViewHolderInt);
                                    } else if (childViewHolderInt.q()) {
                                        childViewHolderInt.b();
                                    }
                                    a(childViewHolderInt);
                                }
                                childViewHolderInt = null;
                            } else {
                                z2 = true;
                            }
                        }
                    }
                    childViewHolderInt = d0Var;
                    if (childViewHolderInt != null) {
                        if (childViewHolderInt.j()) {
                            i6 = childViewHolderInt.f355c;
                            if (i6 >= 0) {
                            }
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append("Inconsistency detected. Invalid view holder adapter position");
                            sb7.append(childViewHolderInt);
                            throw new IndexOutOfBoundsException(d.a.a.a.a.a(RecyclerView.this, sb7));
                        }
                        z6 = RecyclerView.this.mState.g;
                        if (z6) {
                            if (!z) {
                                childViewHolderInt.a(4);
                                if (childViewHolderInt.k()) {
                                    RecyclerView.this.removeDetachedView(childViewHolderInt.a, false);
                                    childViewHolderInt.n.b(childViewHolderInt);
                                } else if (childViewHolderInt.q()) {
                                    childViewHolderInt.b();
                                }
                                a(childViewHolderInt);
                            }
                            childViewHolderInt = null;
                        } else {
                            z2 = true;
                        }
                    }
                }
            }
            if (childViewHolderInt == null) {
                iA2 = RecyclerView.this.mAdapterHelper.a(i, 0);
                if (iA2 >= 0) {
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append("Inconsistency detected. Invalid item position ");
                sb8.append(i);
                sb8.append("(offset:");
                sb8.append(iA2);
                sb8.append(").state:");
                sb8.append(RecyclerView.this.mState.a());
                throw new IndexOutOfBoundsException(d.a.a.a.a.a(RecyclerView.this, sb8));
            }
            if (z2) {
                childViewHolderInt.a(0, ProgressReportingInputStream.NOTIFICATION_THRESHOLD);
                if (RecyclerView.this.mState.j) {
                    l.d(childViewHolderInt);
                    RecyclerView recyclerView6 = RecyclerView.this;
                    l lVar2 = recyclerView6.mItemAnimator;
                    a0 a0Var2 = recyclerView6.mState;
                    childViewHolderInt.e();
                    RecyclerView.this.recordAnimationInfoIfBouncedHiddenView(childViewHolderInt, lVar2.c(childViewHolderInt));
                }
            }
            if (RecyclerView.this.mState.g) {
                if (childViewHolderInt.g()) {
                    iA = RecyclerView.this.mAdapterHelper.a(i, 0);
                    RecyclerView recyclerView7 = RecyclerView.this;
                    childViewHolderInt.r = recyclerView7;
                    i2 = childViewHolderInt.f;
                    nanoTime = recyclerView7.getNanoTime();
                    if (j != RecyclerView.FOREVER_NS) {
                        j2 = this.g.a(i2).f377d;
                        if (j2 != 0) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        z4 = z3;
                    }
                    gVar = RecyclerView.this.mAdapter;
                    if (gVar == null) {
                        throw null;
                    }
                    childViewHolderInt.f355c = iA;
                    if (gVar.f358b) {
                        childViewHolderInt.f357e = gVar.a(iA);
                    }
                    childViewHolderInt.a(1, 519);
                    c.h.h.b.a(RecyclerView.TRACE_BIND_VIEW_TAG);
                    childViewHolderInt.e();
                    gVar.a(childViewHolderInt, iA);
                    list = childViewHolderInt.k;
                    if (list != null) {
                        list.clear();
                    }
                    childViewHolderInt.j &= -1025;
                    layoutParams = childViewHolderInt.a.getLayoutParams();
                    if (layoutParams instanceof p) {
                        ((p) layoutParams).f372c = true;
                    }
                    c.h.h.b.a();
                    long nanoTime5 = RecyclerView.this.getNanoTime();
                    u uVar4 = this.g;
                    long j6 = nanoTime5 - nanoTime;
                    u.a aVarA4 = uVar4.a(childViewHolderInt.f);
                    aVarA4.f377d = uVar4.a(aVarA4.f377d, j6);
                    if (RecyclerView.this.isAccessibilityEnabled()) {
                        view = childViewHolderInt.a;
                        if (c.h.l.p.j(view) == 0) {
                            c.h.l.p.h(view, 1);
                        }
                        uVar = RecyclerView.this.mAccessibilityDelegate;
                        if (uVar != null) {
                            aVarA = uVar.a();
                            if (aVarA instanceof c.s.d.u.a) {
                                aVar = (c.s.d.u.a) aVarA;
                                if (aVar == null) {
                                    throw null;
                                }
                                aVarB = c.h.l.p.b(view);
                                if (aVarB != null) {
                                    aVar.f1442e.put(view, aVarB);
                                }
                            }
                            c.h.l.p.a(view, aVarA);
                        }
                    }
                    if (RecyclerView.this.mState.g) {
                        childViewHolderInt.g = i;
                    }
                } else {
                    iA = RecyclerView.this.mAdapterHelper.a(i, 0);
                    RecyclerView recyclerView8 = RecyclerView.this;
                    childViewHolderInt.r = recyclerView8;
                    i2 = childViewHolderInt.f;
                    nanoTime = recyclerView8.getNanoTime();
                    if (j != RecyclerView.FOREVER_NS) {
                        j2 = this.g.a(i2).f377d;
                        if (j2 != 0) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                        }
                    }
                    gVar = RecyclerView.this.mAdapter;
                    if (gVar == null) {
                        throw null;
                    }
                    childViewHolderInt.f355c = iA;
                    if (gVar.f358b) {
                        childViewHolderInt.f357e = gVar.a(iA);
                    }
                    childViewHolderInt.a(1, 519);
                    c.h.h.b.a(RecyclerView.TRACE_BIND_VIEW_TAG);
                    childViewHolderInt.e();
                    gVar.a(childViewHolderInt, iA);
                    list = childViewHolderInt.k;
                    if (list != null) {
                        list.clear();
                    }
                    childViewHolderInt.j &= -1025;
                    layoutParams = childViewHolderInt.a.getLayoutParams();
                    if (layoutParams instanceof p) {
                        ((p) layoutParams).f372c = true;
                    }
                    c.h.h.b.a();
                    long nanoTime6 = RecyclerView.this.getNanoTime();
                    u uVar5 = this.g;
                    long j7 = nanoTime6 - nanoTime;
                    u.a aVarA5 = uVar5.a(childViewHolderInt.f);
                    aVarA5.f377d = uVar5.a(aVarA5.f377d, j7);
                    if (RecyclerView.this.isAccessibilityEnabled()) {
                        view = childViewHolderInt.a;
                        if (c.h.l.p.j(view) == 0) {
                            c.h.l.p.h(view, 1);
                        }
                        uVar = RecyclerView.this.mAccessibilityDelegate;
                        if (uVar != null) {
                            aVarA = uVar.a();
                            if (aVarA instanceof c.s.d.u.a) {
                                aVar = (c.s.d.u.a) aVarA;
                                if (aVar == null) {
                                    throw null;
                                }
                                aVarB = c.h.l.p.b(view);
                                if (aVarB != null) {
                                    aVar.f1442e.put(view, aVarB);
                                }
                            }
                            c.h.l.p.a(view, aVarA);
                        }
                    }
                    if (RecyclerView.this.mState.g) {
                        childViewHolderInt.g = i;
                    }
                }
            } else if (childViewHolderInt.g()) {
                iA = RecyclerView.this.mAdapterHelper.a(i, 0);
                RecyclerView recyclerView9 = RecyclerView.this;
                childViewHolderInt.r = recyclerView9;
                i2 = childViewHolderInt.f;
                nanoTime = recyclerView9.getNanoTime();
                if (j != RecyclerView.FOREVER_NS) {
                    j2 = this.g.a(i2).f377d;
                    if (j2 != 0) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                    }
                }
                gVar = RecyclerView.this.mAdapter;
                if (gVar == null) {
                    throw null;
                }
                childViewHolderInt.f355c = iA;
                if (gVar.f358b) {
                    childViewHolderInt.f357e = gVar.a(iA);
                }
                childViewHolderInt.a(1, 519);
                c.h.h.b.a(RecyclerView.TRACE_BIND_VIEW_TAG);
                childViewHolderInt.e();
                gVar.a(childViewHolderInt, iA);
                list = childViewHolderInt.k;
                if (list != null) {
                    list.clear();
                }
                childViewHolderInt.j &= -1025;
                layoutParams = childViewHolderInt.a.getLayoutParams();
                if (layoutParams instanceof p) {
                    ((p) layoutParams).f372c = true;
                }
                c.h.h.b.a();
                long nanoTime7 = RecyclerView.this.getNanoTime();
                u uVar6 = this.g;
                long j8 = nanoTime7 - nanoTime;
                u.a aVarA6 = uVar6.a(childViewHolderInt.f);
                aVarA6.f377d = uVar6.a(aVarA6.f377d, j8);
                if (RecyclerView.this.isAccessibilityEnabled()) {
                    view = childViewHolderInt.a;
                    if (c.h.l.p.j(view) == 0) {
                        c.h.l.p.h(view, 1);
                    }
                    uVar = RecyclerView.this.mAccessibilityDelegate;
                    if (uVar != null) {
                        aVarA = uVar.a();
                        if (aVarA instanceof c.s.d.u.a) {
                            aVar = (c.s.d.u.a) aVarA;
                            if (aVar == null) {
                                throw null;
                            }
                            aVarB = c.h.l.p.b(view);
                            if (aVarB != null) {
                                aVar.f1442e.put(view, aVarB);
                            }
                        }
                        c.h.l.p.a(view, aVarA);
                    }
                }
                if (RecyclerView.this.mState.g) {
                    childViewHolderInt.g = i;
                }
            } else {
                iA = RecyclerView.this.mAdapterHelper.a(i, 0);
                RecyclerView recyclerView10 = RecyclerView.this;
                childViewHolderInt.r = recyclerView10;
                i2 = childViewHolderInt.f;
                nanoTime = recyclerView10.getNanoTime();
                if (j != RecyclerView.FOREVER_NS) {
                    j2 = this.g.a(i2).f377d;
                    if (j2 != 0) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                    }
                }
                gVar = RecyclerView.this.mAdapter;
                if (gVar == null) {
                    throw null;
                }
                childViewHolderInt.f355c = iA;
                if (gVar.f358b) {
                    childViewHolderInt.f357e = gVar.a(iA);
                }
                childViewHolderInt.a(1, 519);
                c.h.h.b.a(RecyclerView.TRACE_BIND_VIEW_TAG);
                childViewHolderInt.e();
                gVar.a(childViewHolderInt, iA);
                list = childViewHolderInt.k;
                if (list != null) {
                    list.clear();
                }
                childViewHolderInt.j &= -1025;
                layoutParams = childViewHolderInt.a.getLayoutParams();
                if (layoutParams instanceof p) {
                    ((p) layoutParams).f372c = true;
                }
                c.h.h.b.a();
                long nanoTime8 = RecyclerView.this.getNanoTime();
                u uVar7 = this.g;
                long j9 = nanoTime8 - nanoTime;
                u.a aVarA7 = uVar7.a(childViewHolderInt.f);
                aVarA7.f377d = uVar7.a(aVarA7.f377d, j9);
                if (RecyclerView.this.isAccessibilityEnabled()) {
                    view = childViewHolderInt.a;
                    if (c.h.l.p.j(view) == 0) {
                        c.h.l.p.h(view, 1);
                    }
                    uVar = RecyclerView.this.mAccessibilityDelegate;
                    if (uVar != null) {
                        aVarA = uVar.a();
                        if (aVarA instanceof c.s.d.u.a) {
                            aVar = (c.s.d.u.a) aVarA;
                            if (aVar == null) {
                                throw null;
                            }
                            aVarB = c.h.l.p.b(view);
                            if (aVarB != null) {
                                aVar.f1442e.put(view, aVarB);
                            }
                        }
                        c.h.l.p.a(view, aVarA);
                    }
                }
                if (RecyclerView.this.mState.g) {
                    childViewHolderInt.g = i;
                }
            }
            layoutParams2 = childViewHolderInt.a.getLayoutParams();
            if (layoutParams2 != null) {
                if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                    layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams2);
                } else {
                    pVar = (p) layoutParams2;
                }
                pVar.a = childViewHolderInt;
                if (z2) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                pVar.f373d = z5;
                return childViewHolderInt;
            }
            layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
            pVar = (p) layoutParamsGenerateLayoutParams;
            childViewHolderInt.a.setLayoutParams(pVar);
            pVar.a = childViewHolderInt;
            if (z2) {
                z5 = false;
            } else {
                z5 = false;
            }
            pVar.f373d = z5;
            return childViewHolderInt;
        }

        public void a() {
            this.a.clear();
            c();
        }

        public void a(View view) {
            d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.l()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (childViewHolderInt.k()) {
                childViewHolderInt.n.b(childViewHolderInt);
            } else if (childViewHolderInt.q()) {
                childViewHolderInt.b();
            }
            a(childViewHolderInt);
            if (RecyclerView.this.mItemAnimator == null || childViewHolderInt.i()) {
                return;
            }
            RecyclerView.this.mItemAnimator.b(childViewHolderInt);
        }

        public final void a(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:47:0x0098 A[PHI: r1
          0x0098: PHI (r1v5 boolean) = (r1v0 boolean), (r1v8 boolean) binds: [B:24:0x0040, B:45:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
        public void a(d0 d0Var) {
            boolean z = false;
            boolean z2 = true;
            if (d0Var.k() || d0Var.a.getParent() != null) {
                StringBuilder sbA = d.a.a.a.a.a("Scrapped or attached views may not be recycled. isScrap:");
                sbA.append(d0Var.k());
                sbA.append(" isAttached:");
                sbA.append(d0Var.a.getParent() != null);
                throw new IllegalArgumentException(d.a.a.a.a.a(RecyclerView.this, sbA));
            }
            if (d0Var.l()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb.append(d0Var);
                throw new IllegalArgumentException(d.a.a.a.a.a(RecyclerView.this, sb));
            }
            if (d0Var.p()) {
                throw new IllegalArgumentException(d.a.a.a.a.a(RecyclerView.this, d.a.a.a.a.a("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
            }
            boolean z3 = (d0Var.j & 16) == 0 && c.h.l.p.w(d0Var.a);
            g gVar = RecyclerView.this.mAdapter;
            if (gVar != null && z3 && gVar == null) {
                throw null;
            }
            if (d0Var.i()) {
                if (this.f <= 0 || d0Var.b(526)) {
                    z = false;
                } else {
                    int size = this.f379c.size();
                    if (size >= this.f && size > 0) {
                        c(0);
                        size--;
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0 && !RecyclerView.this.mPrefetchRegistry.a(d0Var.f355c)) {
                        do {
                            size--;
                            if (size < 0) {
                                break;
                            }
                        } while (RecyclerView.this.mPrefetchRegistry.a(this.f379c.get(size).f355c));
                        size++;
                    }
                    this.f379c.add(size, d0Var);
                    z = true;
                }
                if (z) {
                    z2 = false;
                } else {
                    a(d0Var, true);
                }
            } else {
                z2 = false;
            }
            RecyclerView.this.mViewInfoStore.d(d0Var);
            if (z || z2 || !z3) {
                return;
            }
            d0Var.r = null;
        }

        public void a(d0 d0Var, boolean z) {
            RecyclerView.clearNestedRecyclerViewIfNotNested(d0Var);
            View view = d0Var.a;
            c.s.d.u uVar = RecyclerView.this.mAccessibilityDelegate;
            if (uVar != null) {
                c.h.l.a aVarA = uVar.a();
                c.h.l.p.a(view, aVarA instanceof c.s.d.u.a ? ((c.s.d.u.a) aVarA).f1442e.remove(view) : null);
            }
            if (z) {
                w wVar = RecyclerView.this.mRecyclerListener;
                if (wVar != null) {
                    ((c.m.n.a.C0035a) wVar).a(d0Var);
                }
                g gVar = RecyclerView.this.mAdapter;
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.mState != null) {
                    recyclerView.mViewInfoStore.d(d0Var);
                }
            }
            d0Var.r = null;
            u uVarB = b();
            if (uVarB == null) {
                throw null;
            }
            int i = d0Var.f;
            ArrayList<d0> arrayList = uVarB.a(i).a;
            if (uVarB.a.get(i).f375b <= arrayList.size()) {
                return;
            }
            d0Var.o();
            arrayList.add(d0Var);
        }

        public View b(int i) {
            return a(i, false, RecyclerView.FOREVER_NS).a;
        }

        public u b() {
            if (this.g == null) {
                this.g = new u();
            }
            return this.g;
        }

        public void b(View view) {
            ArrayList<d0> arrayList;
            d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.b(12) && childViewHolderInt.m() && !RecyclerView.this.canReuseUpdatedViewHolder(childViewHolderInt)) {
                if (this.f378b == null) {
                    this.f378b = new ArrayList<>();
                }
                childViewHolderInt.n = this;
                childViewHolderInt.o = true;
                arrayList = this.f378b;
            } else {
                if (childViewHolderInt.h() && !childViewHolderInt.j() && !RecyclerView.this.mAdapter.f358b) {
                    throw new IllegalArgumentException(d.a.a.a.a.a(RecyclerView.this, d.a.a.a.a.a("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
                }
                childViewHolderInt.n = this;
                childViewHolderInt.o = false;
                arrayList = this.a;
            }
            arrayList.add(childViewHolderInt);
        }

        public void b(d0 d0Var) {
            (d0Var.o ? this.f378b : this.a).remove(d0Var);
            d0Var.n = null;
            d0Var.o = false;
            d0Var.b();
        }

        public void c() {
            for (int size = this.f379c.size() - 1; size >= 0; size--) {
                c(size);
            }
            this.f379c.clear();
            if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                c.s.d.m.b bVar = RecyclerView.this.mPrefetchRegistry;
                int[] iArr = bVar.f1425c;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                bVar.f1426d = 0;
            }
        }

        public void c(int i) {
            a(this.f379c.get(i), true);
            this.f379c.remove(i);
        }

        public void d() {
            o oVar = RecyclerView.this.mLayout;
            this.f = this.f381e + (oVar != null ? oVar.m : 0);
            for (int size = this.f379c.size() - 1; size >= 0 && this.f379c.size() > this.f; size--) {
                c(size);
            }
        }
    }

    public interface w {
    }

    public class x extends i {
        public x() {
        }

        public void a() {
            if (RecyclerView.POST_UPDATES_ON_ANIMATION) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.mHasFixedSize && recyclerView.mIsAttached) {
                    c.h.l.p.a(recyclerView, recyclerView.mUpdateChildViewsRunnable);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.mAdapterUpdateDuringMeasure = true;
            recyclerView2.requestLayout();
        }
    }

    public static class y extends c.j.a.a {
        public static final Parcelable.Creator<y> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Parcelable f382d;

        public static class a implements Parcelable.ClassLoaderCreator<y> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new y(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public y createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new y(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new y[i];
            }
        }

        public y(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f382d = parcel.readParcelable(classLoader == null ? o.class.getClassLoader() : classLoader);
        }

        public y(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // c.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1129b, i);
            parcel.writeParcelable(this.f382d, 0);
        }
    }

    public static abstract class z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public o f384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f385d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f386e;
        public View f;
        public boolean h;
        public int a = -1;
        public final a g = new a(0, 0);

        public static class a {
            public int a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f387b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f389d = -1;
            public boolean f = false;
            public int g = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f388c = RecyclerView.UNDEFINED_DURATION;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Interpolator f390e = null;

            public a(int i, int i2) {
                this.a = i;
                this.f387b = i2;
            }

            public void a(int i, int i2, int i3, Interpolator interpolator) {
                this.a = i;
                this.f387b = i2;
                this.f388c = i3;
                this.f390e = interpolator;
                this.f = true;
            }

            public void a(RecyclerView recyclerView) {
                int i = this.f389d;
                if (i >= 0) {
                    this.f389d = -1;
                    recyclerView.jumpToPositionForSmoothScroller(i);
                    this.f = false;
                    return;
                }
                if (!this.f) {
                    this.g = 0;
                    return;
                }
                if (this.f390e != null && this.f388c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                int i2 = this.f388c;
                if (i2 < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
                recyclerView.mViewFlinger.a(this.a, this.f387b, i2, this.f390e);
                int i3 = this.g + 1;
                this.g = i3;
                if (i3 > 10) {
                    Log.e(RecyclerView.TAG, "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.f = false;
            }
        }

        public interface b {
            PointF a(int i);
        }

        public PointF a(int i) {
            Object obj = this.f384c;
            if (obj instanceof b) {
                return ((b) obj).a(i);
            }
            StringBuilder sbA = d.a.a.a.a.a("You should override computeScrollVectorForPosition when the LayoutManager does not implement ");
            sbA.append(b.class.getCanonicalName());
            Log.w(RecyclerView.TAG, sbA.toString());
            return null;
        }

        public abstract void a();

        public void a(int i, int i2) {
            PointF pointFA;
            RecyclerView recyclerView = this.f383b;
            if (this.a == -1 || recyclerView == null) {
                b();
            }
            if (this.f385d && this.f == null && this.f384c != null && (pointFA = a(this.a)) != null && (pointFA.x != 0.0f || pointFA.y != 0.0f)) {
                recyclerView.scrollStep((int) Math.signum(pointFA.x), (int) Math.signum(pointFA.y), null);
            }
            this.f385d = false;
            View view = this.f;
            if (view != null) {
                if (this.f383b.getChildLayoutPosition(view) == this.a) {
                    a(this.f, recyclerView.mState, this.g);
                    this.g.a(recyclerView);
                    b();
                } else {
                    Log.e(RecyclerView.TAG, "Passed over target position while smooth scrolling.");
                    this.f = null;
                }
            }
            if (this.f386e) {
                a0 a0Var = recyclerView.mState;
                a aVar = this.g;
                c.s.d.o oVar = (c.s.d.o) this;
                if (oVar.f383b.mLayout.d() == 0) {
                    oVar.b();
                } else {
                    int i3 = oVar.o;
                    int i4 = i3 - i;
                    if (i3 * i4 <= 0) {
                        i4 = 0;
                    }
                    oVar.o = i4;
                    int i5 = oVar.p;
                    int i6 = i5 - i2;
                    if (i5 * i6 <= 0) {
                        i6 = 0;
                    }
                    oVar.p = i6;
                    if (oVar.o == 0 && i6 == 0) {
                        oVar.a(aVar);
                    }
                }
                boolean z = this.g.f389d >= 0;
                this.g.a(recyclerView);
                if (z && this.f386e) {
                    this.f385d = true;
                    recyclerView.mViewFlinger.a();
                }
            }
        }

        public abstract void a(View view, a0 a0Var, a aVar);

        public View b(int i) {
            return this.f383b.mLayout.b(i);
        }

        public final void b() {
            if (this.f386e) {
                this.f386e = false;
                a();
                this.f383b.mState.a = -1;
                this.f = null;
                this.a = -1;
                this.f385d = false;
                o oVar = this.f384c;
                if (oVar.g == this) {
                    oVar.g = null;
                }
                this.f384c = null;
                this.f383b = null;
            }
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        FORCE_INVALIDATE_DISPLAY_LIST = i2 == 18 || i2 == 19 || i2 == 20;
        ALLOW_SIZE_IN_UNSPECIFIED_SPEC = Build.VERSION.SDK_INT >= 23;
        int i3 = Build.VERSION.SDK_INT;
        POST_UPDATES_ON_ANIMATION = true;
        ALLOW_THREAD_GAP_WORK = i3 >= 21;
        FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
        IGNORE_DETACHED_FOCUSED_CHILD = false;
        Class<?> cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new c();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.s.a.recyclerViewStyle);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mObserver = new x();
        this.mRecycler = new v();
        this.mViewInfoStore = new c.s.d.z();
        this.mUpdateChildViewsRunnable = new a();
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = new k();
        this.mItemAnimator = new c.s.d.k();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        boolean z2 = true;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new c0();
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new c.s.d.m.b() : null;
        this.mState = new a0();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new m();
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new b();
        this.mViewInfoProcessCallback = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = c.h.l.t.b(viewConfiguration, context);
        this.mScaledVerticalScrollFactor = Build.VERSION.SDK_INT >= 26 ? viewConfiguration.getScaledVerticalScrollFactor() : c.h.l.t.a(viewConfiguration, context);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.a = this.mItemAnimatorListener;
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (c.h.l.p.j(this) == 0) {
            c.h.l.p.h(this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new c.s.d.u(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.s.c.RecyclerView, i2, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, c.s.c.RecyclerView, attributeSet, typedArrayObtainStyledAttributes, i2, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(c.s.c.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(c.s.c.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE);
        }
        this.mClipToPadding = typedArrayObtainStyledAttributes.getBoolean(c.s.c.RecyclerView_android_clipToPadding, true);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(c.s.c.RecyclerView_fastScrollEnabled, false);
        this.mEnableFastScroller = z3;
        if (z3) {
            initFastScroller((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(c.s.c.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(c.s.c.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(c.s.c.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(c.s.c.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArrayObtainStyledAttributes.recycle();
        createLayoutManager(context, string, attributeSet, i2, 0);
        if (Build.VERSION.SDK_INT >= 21) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, NESTED_SCROLLING_ATTRS, i2, 0);
            if (Build.VERSION.SDK_INT >= 29) {
                saveAttributeDataForStyleable(context, NESTED_SCROLLING_ATTRS, attributeSet, typedArrayObtainStyledAttributes2, i2, 0);
            }
            z2 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
            typedArrayObtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z2);
    }

    private void addAnimatingView(d0 d0Var) {
        View view = d0Var.a;
        boolean z2 = view.getParent() == this;
        this.mRecycler.b(getChildViewHolder(view));
        if (d0Var.l()) {
            this.mChildHelper.a(view, -1, view.getLayoutParams(), true);
            return;
        }
        c.s.d.b bVar = this.mChildHelper;
        if (!z2) {
            bVar.a(view, -1, true);
            return;
        }
        int iIndexOfChild = RecyclerView.this.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            bVar.f1381b.e(iIndexOfChild);
            bVar.a(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    private void animateChange(d0 d0Var, d0 d0Var2, l.c cVar, l.c cVar2, boolean z2, boolean z3) {
        d0Var.a(false);
        if (z2) {
            addAnimatingView(d0Var);
        }
        if (d0Var != d0Var2) {
            if (z3) {
                addAnimatingView(d0Var2);
            }
            d0Var.h = d0Var2;
            addAnimatingView(d0Var);
            this.mRecycler.b(d0Var);
            d0Var2.a(false);
            d0Var2.i = d0Var;
        }
        if (this.mItemAnimator.a(d0Var, d0Var2, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    public static void clearNestedRecyclerViewIfNotNested(d0 d0Var) {
        WeakReference<RecyclerView> weakReference = d0Var.f354b;
        if (weakReference == null) {
            return;
        }
        Object parent = weakReference.get();
        while (true) {
            View view = (View) parent;
            while (true) {
                if (view == null) {
                    d0Var.f354b = null;
                    return;
                } else {
                    if (view == d0Var.a) {
                        return;
                    }
                    parent = view.getParent();
                    if (parent instanceof View) {
                        break;
                    } else {
                        view = null;
                    }
                }
            }
        }
    }

    private void createLayoutManager(Context context, String str, AttributeSet attributeSet, int i2, int i3) {
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String fullClassName = getFullClassName(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(fullClassName, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(o.class);
                Object[] objArr = null;
                try {
                    constructor = clsAsSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i2), Integer.valueOf(i3)};
                } catch (NoSuchMethodException e2) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                    } catch (NoSuchMethodException e3) {
                        e3.initCause(e2);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + fullClassName, e3);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((o) constructor.newInstance(objArr));
            } catch (ClassCastException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + fullClassName, e4);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + fullClassName, e5);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + fullClassName, e6);
            } catch (InstantiationException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e8);
            }
        }
    }

    private boolean didChildRangeChange(int i2, int i3) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] iArr = this.mMinMaxLayoutPositions;
        return (iArr[0] == i2 && iArr[1] == i3) ? false : true;
    }

    private void dispatchContentChangedIfNecessary() {
        int i2 = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (i2 == 0 || !isAccessibilityEnabled()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        if (Build.VERSION.SDK_INT >= 19) {
            accessibilityEventObtain.setContentChangeTypes(i2);
        }
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void dispatchLayoutStep1() {
        this.mState.a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.i = false;
        startInterceptRequestLayout();
        c.s.d.z zVar = this.mViewInfoStore;
        zVar.a.clear();
        zVar.f1451b.a();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        a0 a0Var = this.mState;
        a0Var.h = a0Var.j && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        a0 a0Var2 = this.mState;
        a0Var2.g = a0Var2.k;
        a0Var2.f348e = this.mAdapter.a();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.j) {
            int iA = this.mChildHelper.a();
            for (int i2 = 0; i2 < iA; i2++) {
                d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.b(i2));
                if (!childViewHolderInt.p() && (!childViewHolderInt.h() || this.mAdapter.f358b)) {
                    l lVar = this.mItemAnimator;
                    l.d(childViewHolderInt);
                    childViewHolderInt.e();
                    this.mViewInfoStore.b(childViewHolderInt, lVar.c(childViewHolderInt));
                    if (this.mState.h && childViewHolderInt.m() && !childViewHolderInt.j() && !childViewHolderInt.p() && !childViewHolderInt.h()) {
                        this.mViewInfoStore.f1451b.c(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.k) {
            saveOldPositions();
            a0 a0Var3 = this.mState;
            boolean z2 = a0Var3.f;
            a0Var3.f = false;
            this.mLayout.c(this.mRecycler, a0Var3);
            this.mState.f = z2;
            for (int i3 = 0; i3 < this.mChildHelper.a(); i3++) {
                d0 childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.b(i3));
                if (!childViewHolderInt2.p()) {
                    c.s.d.z.a orDefault = this.mViewInfoStore.a.getOrDefault(childViewHolderInt2, null);
                    if (!((orDefault == null || (orDefault.a & 4) == 0) ? false : true)) {
                        l.d(childViewHolderInt2);
                        boolean zB = childViewHolderInt2.b(ProgressReportingInputStream.NOTIFICATION_THRESHOLD);
                        l lVar2 = this.mItemAnimator;
                        childViewHolderInt2.e();
                        l.c cVarC = lVar2.c(childViewHolderInt2);
                        if (zB) {
                            recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, cVarC);
                        } else {
                            c.s.d.z zVar2 = this.mViewInfoStore;
                            c.s.d.z.a orDefault2 = zVar2.a.getOrDefault(childViewHolderInt2, null);
                            if (orDefault2 == null) {
                                orDefault2 = c.s.d.z.a.a();
                                zVar2.a.put(childViewHolderInt2, orDefault2);
                            }
                            orDefault2.a |= 2;
                            orDefault2.f1453b = cVarC;
                        }
                    }
                }
            }
        }
        clearOldPositions();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f347d = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.a(6);
        this.mAdapterHelper.b();
        this.mState.f348e = this.mAdapter.a();
        a0 a0Var = this.mState;
        a0Var.f346c = 0;
        a0Var.g = false;
        this.mLayout.c(this.mRecycler, a0Var);
        a0 a0Var2 = this.mState;
        a0Var2.f = false;
        this.mPendingSavedState = null;
        a0Var2.j = a0Var2.j && this.mItemAnimator != null;
        this.mState.f347d = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x0147  */
    /* JADX WARN: Code duplicated, block: B:69:0x0169  */
    private void dispatchLayoutStep3() {
        boolean zA;
        this.mState.a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        a0 a0Var = this.mState;
        a0Var.f347d = 1;
        if (a0Var.j) {
            for (int iA = this.mChildHelper.a() - 1; iA >= 0; iA--) {
                d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.b(iA));
                if (!childViewHolderInt.p()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    if (this.mItemAnimator == null) {
                        throw null;
                    }
                    l.c cVar = new l.c();
                    View view = childViewHolderInt.a;
                    cVar.a = view.getLeft();
                    cVar.f363b = view.getTop();
                    view.getRight();
                    view.getBottom();
                    d0 d0VarB = this.mViewInfoStore.f1451b.b(changedHolderKey, null);
                    if (d0VarB == null || d0VarB.p()) {
                        this.mViewInfoStore.a(childViewHolderInt, cVar);
                    } else {
                        boolean zB = this.mViewInfoStore.b(d0VarB);
                        boolean zB2 = this.mViewInfoStore.b(childViewHolderInt);
                        if (zB && d0VarB == childViewHolderInt) {
                            this.mViewInfoStore.a(childViewHolderInt, cVar);
                        } else {
                            l.c cVarA = this.mViewInfoStore.a(d0VarB, 4);
                            this.mViewInfoStore.a(childViewHolderInt, cVar);
                            l.c cVarA2 = this.mViewInfoStore.a(childViewHolderInt, 8);
                            if (cVarA == null) {
                                handleMissingPreInfoForChangeError(changedHolderKey, childViewHolderInt, d0VarB);
                            } else {
                                animateChange(d0VarB, childViewHolderInt, cVarA, cVarA2, zB, zB2);
                            }
                        }
                    }
                }
            }
            c.s.d.z zVar = this.mViewInfoStore;
            c.s.d.z.b bVar = this.mViewInfoProcessCallback;
            int i2 = zVar.a.f854d;
            while (true) {
                i2--;
                if (i2 < 0) {
                    break;
                }
                d0 d0VarC = zVar.a.c(i2);
                c.s.d.z.a aVarD = zVar.a.d(i2);
                int i3 = aVarD.a;
                if ((i3 & 3) == 3) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.mLayout.b(d0VarC.a, recyclerView.mRecycler);
                } else if ((i3 & 1) != 0) {
                    l.c cVar2 = aVarD.f1453b;
                    if (cVar2 == null) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        recyclerView2.mLayout.b(d0VarC.a, recyclerView2.mRecycler);
                    } else {
                        l.c cVar3 = aVarD.f1454c;
                        d dVar = (d) bVar;
                        RecyclerView.this.mRecycler.b(d0VarC);
                        RecyclerView.this.animateDisappearance(d0VarC, cVar2, cVar3);
                    }
                } else if ((i3 & 14) == 14) {
                    RecyclerView.this.animateAppearance(d0VarC, aVarD.f1453b, aVarD.f1454c);
                } else if ((i3 & 12) == 12) {
                    l.c cVar4 = aVarD.f1453b;
                    l.c cVar5 = aVarD.f1454c;
                    d dVar2 = (d) bVar;
                    if (dVar2 == null) {
                        throw null;
                    }
                    d0VarC.a(false);
                    RecyclerView recyclerView3 = RecyclerView.this;
                    boolean z2 = recyclerView3.mDataSetHasChangedAfterLayout;
                    l lVar = recyclerView3.mItemAnimator;
                    if (!z2) {
                        c.s.d.v vVar = (c.s.d.v) lVar;
                        if (vVar == null) {
                            throw null;
                        }
                        if (cVar4.a == cVar5.a && cVar4.f363b == cVar5.f363b) {
                            vVar.a(d0VarC);
                            zA = false;
                        } else {
                            zA = vVar.a(d0VarC, cVar4.a, cVar4.f363b, cVar5.a, cVar5.f363b);
                        }
                        if (zA) {
                            RecyclerView.this.postAnimationRunner();
                        }
                    } else if (lVar.a(d0VarC, d0VarC, cVar4, cVar5)) {
                        RecyclerView.this.postAnimationRunner();
                    }
                } else if ((i3 & 4) != 0) {
                    l.c cVar6 = aVarD.f1453b;
                    d dVar3 = (d) bVar;
                    RecyclerView.this.mRecycler.b(d0VarC);
                    RecyclerView.this.animateDisappearance(d0VarC, cVar6, null);
                } else if ((i3 & 8) != 0) {
                    RecyclerView.this.animateAppearance(d0VarC, aVarD.f1453b, aVarD.f1454c);
                }
                c.s.d.z.a.a(aVarD);
            }
        }
        this.mLayout.c(this.mRecycler);
        a0 a0Var2 = this.mState;
        a0Var2.f345b = a0Var2.f348e;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        a0Var2.j = false;
        a0Var2.k = false;
        this.mLayout.h = false;
        ArrayList<d0> arrayList = this.mRecycler.f378b;
        if (arrayList != null) {
            arrayList.clear();
        }
        o oVar = this.mLayout;
        if (oVar.n) {
            oVar.m = 0;
            oVar.n = false;
            this.mRecycler.d();
        }
        this.mLayout.g(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        c.s.d.z zVar2 = this.mViewInfoStore;
        zVar2.a.clear();
        zVar2.f1451b.a();
        int[] iArr = this.mMinMaxLayoutPositions;
        if (didChildRangeChange(iArr[0], iArr[1])) {
            dispatchOnScrolled(0, 0);
        }
        recoverFocusFromState();
        resetFocusInfo();
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        s sVar = this.mInterceptingOnItemTouchListener;
        if (sVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return findInterceptingOnItemTouchListener(motionEvent);
        }
        sVar.b(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.mInterceptingOnItemTouchListener = null;
        }
        return true;
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = this.mOnItemTouchListeners.get(i2);
            if (sVar.a(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = sVar;
                return true;
            }
        }
        return false;
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int iA = this.mChildHelper.a();
        if (iA == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = UNDEFINED_DURATION;
        for (int i4 = 0; i4 < iA; i4++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.b(i4));
            if (!childViewHolderInt.p()) {
                int iD = childViewHolderInt.d();
                if (iD < i2) {
                    i2 = iD;
                }
                if (iD > i3) {
                    i3 = iD;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView recyclerViewFindNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i2));
            if (recyclerViewFindNestedRecyclerView != null) {
                return recyclerViewFindNestedRecyclerView;
            }
        }
        return null;
    }

    private View findNextViewToFocus() {
        d0 d0VarFindViewHolderForAdapterPosition;
        int i2 = this.mState.l;
        if (i2 == -1) {
            i2 = 0;
        }
        int iA = this.mState.a();
        for (int i3 = i2; i3 < iA; i3++) {
            d0 d0VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i3);
            if (d0VarFindViewHolderForAdapterPosition2 == null) {
                break;
            }
            if (d0VarFindViewHolderForAdapterPosition2.a.hasFocusable()) {
                return d0VarFindViewHolderForAdapterPosition2.a;
            }
        }
        int iMin = Math.min(iA, i2);
        do {
            iMin--;
            if (iMin < 0 || (d0VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin)) == null) {
                return null;
            }
        } while (!d0VarFindViewHolderForAdapterPosition.a.hasFocusable());
        return d0VarFindViewHolderForAdapterPosition.a;
    }

    public static d0 getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((p) view.getLayoutParams()).a;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        p pVar = (p) view.getLayoutParams();
        Rect rect2 = pVar.f371b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View view) {
        int id;
        loop0: while (true) {
            id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                }
            }
            break loop0;
        }
        return id;
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(InstructionFileId.DOT)) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private c.h.l.g getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new c.h.l.g(this);
        }
        return this.mScrollingChildHelper;
    }

    private void handleMissingPreInfoForChangeError(long j2, d0 d0Var, d0 d0Var2) {
        int iA = this.mChildHelper.a();
        for (int i2 = 0; i2 < iA; i2++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.b(i2));
            if (childViewHolderInt != d0Var && getChangedHolderKey(childViewHolderInt) == j2) {
                g gVar = this.mAdapter;
                if (gVar == null || !gVar.f358b) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(childViewHolderInt);
                    sb.append(" \n View Holder 2:");
                    sb.append(d0Var);
                    throw new IllegalStateException(d.a.a.a.a.a(this, sb));
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(childViewHolderInt);
                sb2.append(" \n View Holder 2:");
                sb2.append(d0Var);
                throw new IllegalStateException(d.a.a.a.a.a(this, sb2));
            }
        }
        Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + d0Var2 + " cannot be found but it is necessary for " + d0Var + exceptionLabel());
    }

    private boolean hasUpdatedView() {
        int iA = this.mChildHelper.a();
        for (int i2 = 0; i2 < iA; i2++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.b(i2));
            if (childViewHolderInt != null && !childViewHolderInt.p() && childViewHolderInt.m()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        if (c.h.l.p.k(this) != 0 || Build.VERSION.SDK_INT < 26) {
            return;
        }
        setImportantForAutofill(8);
    }

    private void initChildrenHelper() {
        this.mChildHelper = new c.s.d.b(new e());
    }

    private boolean isPreferredNextFocus(View view, View view2, int i2) {
        int i3;
        if (view2 == null || view2 == this || findContainingItemView(view2) == null) {
            return false;
        }
        if (view == null || findContainingItemView(view) == null) {
            return true;
        }
        this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
        this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        offsetDescendantRectToMyCoords(view2, this.mTempRect2);
        byte b2 = -1;
        int i4 = this.mLayout.g() == 1 ? -1 : 1;
        Rect rect = this.mTempRect;
        int i5 = rect.left;
        int i6 = this.mTempRect2.left;
        if ((i5 < i6 || rect.right <= i6) && this.mTempRect.right < this.mTempRect2.right) {
            i3 = 1;
        } else {
            Rect rect2 = this.mTempRect;
            int i7 = rect2.right;
            int i8 = this.mTempRect2.right;
            i3 = ((i7 > i8 || rect2.left >= i8) && this.mTempRect.left > this.mTempRect2.left) ? -1 : 0;
        }
        Rect rect3 = this.mTempRect;
        int i9 = rect3.top;
        int i10 = this.mTempRect2.top;
        if ((i9 < i10 || rect3.bottom <= i10) && this.mTempRect.bottom < this.mTempRect2.bottom) {
            b2 = 1;
        } else {
            Rect rect4 = this.mTempRect;
            int i11 = rect4.bottom;
            int i12 = this.mTempRect2.bottom;
            if ((i11 <= i12 && rect4.top < i12) || this.mTempRect.top <= this.mTempRect2.top) {
                b2 = 0;
            }
        }
        if (i2 == 1) {
            return b2 < 0 || (b2 == 0 && i3 * i4 <= 0);
        }
        if (i2 == 2) {
            return b2 > 0 || (b2 == 0 && i3 * i4 >= 0);
        }
        if (i2 == 17) {
            return i3 < 0;
        }
        if (i2 == 33) {
            return b2 < 0;
        }
        if (i2 == 66) {
            return i3 > 0;
        }
        if (i2 == 130) {
            return b2 > 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Invalid direction: ");
        sb.append(i2);
        throw new IllegalArgumentException(d.a.a.a.a.a(this, sb));
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.mLastTouchX = x2;
            this.mInitialTouchX = x2;
            int y2 = (int) (motionEvent.getY(i2) + 0.5f);
            this.mLastTouchY = y2;
            this.mInitialTouchY = y2;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.t();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z2 = false;
        if (this.mDataSetHasChangedAfterLayout) {
            c.s.d.a aVar = this.mAdapterHelper;
            aVar.a(aVar.f1374b);
            aVar.a(aVar.f1375c);
            aVar.g = 0;
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.a(this);
            }
        }
        if (predictiveItemAnimationsEnabled()) {
            this.mAdapterHelper.d();
        } else {
            this.mAdapterHelper.b();
        }
        boolean z3 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.j = this.mFirstLayoutComplete && this.mItemAnimator != null && (this.mDataSetHasChangedAfterLayout || z3 || this.mLayout.h) && (!this.mDataSetHasChangedAfterLayout || this.mAdapter.f358b);
        a0 a0Var = this.mState;
        if (a0Var.j && z3 && !this.mDataSetHasChangedAfterLayout && predictiveItemAnimationsEnabled()) {
            z2 = true;
        }
        a0Var.k = z2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    private void pullGlows(float f2, float f3, float f4, float f5) {
        boolean z2;
        EdgeEffect edgeEffect;
        float width;
        float height;
        boolean z3 = true;
        if (f3 >= 0.0f) {
            if (f3 > 0.0f) {
                ensureRightGlow();
                edgeEffect = this.mRightGlow;
                width = f3 / getWidth();
                height = f4 / getHeight();
            } else {
                z2 = false;
            }
            if (f5 < 0.0f) {
                ensureTopGlow();
                b.a.a.a.a.a(this.mTopGlow, (-f5) / getHeight(), f2 / getWidth());
            } else if (f5 > 0.0f) {
                ensureBottomGlow();
                b.a.a.a.a.a(this.mBottomGlow, f5 / getHeight(), 1.0f - (f2 / getWidth()));
            } else {
                z3 = z2;
            }
            if (z3 && f3 == 0.0f && f5 == 0.0f) {
                return;
            }
            c.h.l.p.C(this);
        }
        ensureLeftGlow();
        edgeEffect = this.mLeftGlow;
        width = (-f3) / getWidth();
        height = 1.0f - (f4 / getHeight());
        b.a.a.a.a.a(edgeEffect, width, height);
        z2 = true;
        if (f5 < 0.0f) {
            ensureTopGlow();
            b.a.a.a.a.a(this.mTopGlow, (-f5) / getHeight(), f2 / getWidth());
        } else if (f5 > 0.0f) {
            ensureBottomGlow();
            b.a.a.a.a.a(this.mBottomGlow, f5 / getHeight(), 1.0f - (f2 / getWidth()));
        } else {
            z3 = z2;
        }
        if (z3) {
        }
        c.h.l.p.C(this);
    }

    private void recoverFocusFromState() {
        View viewFindViewById;
        if (!this.mPreserveFocusAfterLayout || this.mAdapter == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!IGNORE_DETACHED_FOCUSED_CHILD || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.mChildHelper.c(focusedChild)) {
                    return;
                }
            } else if (this.mChildHelper.a() == 0) {
                requestFocus();
                return;
            }
        }
        long j2 = this.mState.m;
        View viewFindNextViewToFocus = null;
        d0 d0VarFindViewHolderForItemId = (j2 == -1 || !this.mAdapter.f358b) ? null : findViewHolderForItemId(j2);
        if (d0VarFindViewHolderForItemId != null && !this.mChildHelper.c(d0VarFindViewHolderForItemId.a) && d0VarFindViewHolderForItemId.a.hasFocusable()) {
            viewFindNextViewToFocus = d0VarFindViewHolderForItemId.a;
        } else if (this.mChildHelper.a() > 0) {
            viewFindNextViewToFocus = findNextViewToFocus();
        }
        if (viewFindNextViewToFocus != null) {
            int i2 = this.mState.n;
            if (i2 != -1 && (viewFindViewById = viewFindNextViewToFocus.findViewById(i2)) != null && viewFindViewById.isFocusable()) {
                viewFindNextViewToFocus = viewFindViewById;
            }
            viewFindNextViewToFocus.requestFocus();
        }
    }

    private void releaseGlows() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            c.h.l.p.C(this);
        }
    }

    private void requestChildOnScreen(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof p) {
            p pVar = (p) layoutParams;
            if (!pVar.f372c) {
                Rect rect = pVar.f371b;
                Rect rect2 = this.mTempRect;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.a(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    private void resetFocusInfo() {
        a0 a0Var = this.mState;
        a0Var.m = -1L;
        a0Var.l = -1;
        a0Var.n = -1;
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        int iC;
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        d0 d0VarFindContainingViewHolder = focusedChild != null ? findContainingViewHolder(focusedChild) : null;
        if (d0VarFindContainingViewHolder == null) {
            resetFocusInfo();
            return;
        }
        this.mState.m = this.mAdapter.f358b ? d0VarFindContainingViewHolder.f357e : -1L;
        a0 a0Var = this.mState;
        if (this.mDataSetHasChangedAfterLayout) {
            iC = -1;
        } else {
            iC = d0VarFindContainingViewHolder.j() ? d0VarFindContainingViewHolder.f356d : d0VarFindContainingViewHolder.c();
        }
        a0Var.l = iC;
        this.mState.n = getDeepestFocusedViewWithId(d0VarFindContainingViewHolder.a);
    }

    private void setAdapterInternal(g gVar, boolean z2, boolean z3) {
        g gVar2 = this.mAdapter;
        if (gVar2 != null) {
            gVar2.a.unregisterObserver(this.mObserver);
            if (this.mAdapter == null) {
                throw null;
            }
        }
        if (!z2 || z3) {
            removeAndRecycleViews();
        }
        c.s.d.a aVar = this.mAdapterHelper;
        aVar.a(aVar.f1374b);
        aVar.a(aVar.f1375c);
        aVar.g = 0;
        g gVar3 = this.mAdapter;
        this.mAdapter = gVar;
        if (gVar != null) {
            gVar.a.registerObserver(this.mObserver);
        }
        o oVar = this.mLayout;
        if (oVar != null) {
            oVar.a(gVar3, this.mAdapter);
        }
        v vVar = this.mRecycler;
        g gVar4 = this.mAdapter;
        vVar.a();
        u uVarB = vVar.b();
        if (uVarB == null) {
            throw null;
        }
        if (gVar3 != null) {
            uVarB.f374b--;
        }
        if (!z2 && uVarB.f374b == 0) {
            for (int i2 = 0; i2 < uVarB.a.size(); i2++) {
                uVarB.a.valueAt(i2).a.clear();
            }
        }
        if (gVar4 != null) {
            uVarB.f374b++;
        }
        this.mState.f = true;
    }

    private void stopScrollersInternal() {
        z zVar;
        this.mViewFlinger.b();
        o oVar = this.mLayout;
        if (oVar == null || (zVar = oVar.g) == null) {
            return;
        }
        zVar.b();
    }

    public void absorbGlows(int i2, int i3) {
        if (i2 < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i2);
            }
        }
        if (i3 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i3);
            }
        } else if (i3 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i3);
            }
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        c.h.l.p.C(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        o oVar = this.mLayout;
        if (oVar == null || !oVar.a(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    public void addItemDecoration(n nVar) {
        addItemDecoration(nVar, -1);
    }

    public void addItemDecoration(n nVar, int i2) {
        o oVar = this.mLayout;
        if (oVar != null) {
            oVar.a("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            this.mItemDecorations.add(nVar);
        } else {
            this.mItemDecorations.add(i2, nVar);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(q qVar) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(qVar);
    }

    public void addOnItemTouchListener(s sVar) {
        this.mOnItemTouchListeners.add(sVar);
    }

    public void addOnScrollListener(t tVar) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(tVar);
    }

    public void animateAppearance(d0 d0Var, l.c cVar, l.c cVar2) {
        boolean zA;
        d0Var.a(false);
        c.s.d.v vVar = (c.s.d.v) this.mItemAnimator;
        if (vVar == null) {
            throw null;
        }
        if (cVar == null || (cVar.a == cVar2.a && cVar.f363b == cVar2.f363b)) {
            c.s.d.k kVar = (c.s.d.k) vVar;
            kVar.e(d0Var);
            d0Var.a.setAlpha(0.0f);
            kVar.i.add(d0Var);
            zA = true;
        } else {
            zA = vVar.a(d0Var, cVar.a, cVar.f363b, cVar2.a, cVar2.f363b);
        }
        if (zA) {
            postAnimationRunner();
        }
    }

    public void animateDisappearance(d0 d0Var, l.c cVar, l.c cVar2) {
        boolean zA;
        addAnimatingView(d0Var);
        d0Var.a(false);
        c.s.d.v vVar = (c.s.d.v) this.mItemAnimator;
        if (vVar == null) {
            throw null;
        }
        int i2 = cVar.a;
        int i3 = cVar.f363b;
        View view = d0Var.a;
        int left = cVar2 == null ? view.getLeft() : cVar2.a;
        int top = cVar2 == null ? view.getTop() : cVar2.f363b;
        if (d0Var.j() || (i2 == left && i3 == top)) {
            c.s.d.k kVar = (c.s.d.k) vVar;
            kVar.e(d0Var);
            kVar.h.add(d0Var);
            zA = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zA = vVar.a(d0Var, i2, i3, left, top);
        }
        if (zA) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str != null) {
            throw new IllegalStateException(d.a.a.a.a.a(this, d.a.a.a.a.a(str)));
        }
        throw new IllegalStateException(d.a.a.a.a.a(this, d.a.a.a.a.a("Cannot call this method unless RecyclerView is computing a layout or scrolling")));
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(d.a.a.a.a.a(this, d.a.a.a.a.a("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(d.a.a.a.a.a(this, d.a.a.a.a.a(""))));
        }
    }

    public boolean canReuseUpdatedViewHolder(d0 d0Var) {
        l lVar = this.mItemAnimator;
        return lVar == null || lVar.a(d0Var, d0Var.e());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof p) && this.mLayout.a((p) layoutParams);
    }

    public void clearOldPositions() {
        int iB = this.mChildHelper.b();
        for (int i2 = 0; i2 < iB; i2++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i2));
            if (!childViewHolderInt.p()) {
                childViewHolderInt.a();
            }
        }
        v vVar = this.mRecycler;
        int size = vVar.f379c.size();
        for (int i3 = 0; i3 < size; i3++) {
            vVar.f379c.get(i3).a();
        }
        int size2 = vVar.a.size();
        for (int i4 = 0; i4 < size2; i4++) {
            vVar.a.get(i4).a();
        }
        ArrayList<d0> arrayList = vVar.f378b;
        if (arrayList != null) {
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                vVar.f378b.get(i5).a();
            }
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<q> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<t> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        o oVar = this.mLayout;
        if (oVar != null && oVar.a()) {
            return this.mLayout.a(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        o oVar = this.mLayout;
        if (oVar != null && oVar.a()) {
            return this.mLayout.b(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        o oVar = this.mLayout;
        if (oVar != null && oVar.a()) {
            return this.mLayout.c(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        o oVar = this.mLayout;
        if (oVar != null && oVar.b()) {
            return this.mLayout.d(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        o oVar = this.mLayout;
        if (oVar != null && oVar.b()) {
            return this.mLayout.e(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        o oVar = this.mLayout;
        if (oVar != null && oVar.b()) {
            return this.mLayout.f(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i2, int i3) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            zIsFinished = false;
        } else {
            this.mLeftGlow.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.mRightGlow.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.mTopGlow.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.mBottomGlow.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            c.h.l.p.C(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            c.h.h.b.a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            c.h.h.b.a();
            return;
        }
        if (this.mAdapterHelper.c()) {
            if ((this.mAdapterHelper.g & 4) != 0) {
                if (!((this.mAdapterHelper.g & 11) != 0)) {
                    c.h.h.b.a(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
                    startInterceptRequestLayout();
                    onEnterLayoutOrScroll();
                    this.mAdapterHelper.d();
                    if (!this.mLayoutWasDefered) {
                        if (hasUpdatedView()) {
                            dispatchLayout();
                        } else {
                            this.mAdapterHelper.a();
                        }
                    }
                    stopInterceptRequestLayout(true);
                    onExitLayoutOrScroll();
                } else {
                    if (this.mAdapterHelper.c()) {
                        return;
                    }
                    c.h.h.b.a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                    dispatchLayout();
                }
            } else {
                if (this.mAdapterHelper.c()) {
                    return;
                }
                c.h.h.b.a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                dispatchLayout();
            }
            c.h.h.b.a();
        }
    }

    public void defaultOnMeasure(int i2, int i3) {
        setMeasuredDimension(o.a(i2, getPaddingRight() + getPaddingLeft(), c.h.l.p.n(this)), o.a(i3, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void dispatchChildAttached(View view) {
        d0 childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        g gVar = this.mAdapter;
        if (gVar != null && childViewHolderInt != null) {
            gVar.a(childViewHolderInt);
        }
        List<q> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).a(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        d0 childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        g gVar = this.mAdapter;
        if (gVar != null && childViewHolderInt != null && gVar == null) {
            throw null;
        }
        List<q> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).b(view);
            }
        }
    }

    public void dispatchLayout() {
        String str;
        if (this.mAdapter == null) {
            str = "No adapter attached; skipping layout";
        } else {
            if (this.mLayout != null) {
                a0 a0Var = this.mState;
                boolean z2 = false;
                a0Var.i = false;
                if (a0Var.f347d != 1) {
                    c.s.d.a aVar = this.mAdapterHelper;
                    if (!aVar.f1375c.isEmpty() && !aVar.f1374b.isEmpty()) {
                        z2 = true;
                    }
                    if (!z2 && this.mLayout.q == getWidth() && this.mLayout.r == getHeight()) {
                        this.mLayout.b(this);
                    }
                    dispatchLayoutStep3();
                    return;
                }
                dispatchLayoutStep1();
                this.mLayout.b(this);
                dispatchLayoutStep2();
                dispatchLayoutStep3();
                return;
            }
            str = "No layout manager attached; skipping layout";
        }
        Log.e(TAG, str);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().a(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().a(i2, i3, iArr, iArr2, 0);
    }

    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().a(i2, i3, iArr, iArr2, i4);
    }

    public final void dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().a(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().a(i2, i3, i4, i5, iArr);
    }

    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        return getScrollingChildHelper().a(i2, i3, i4, i5, iArr, i6, null);
    }

    public void dispatchOnScrollStateChanged(int i2) {
        o oVar = this.mLayout;
        if (oVar != null) {
            oVar.f(i2);
        }
        onScrollStateChanged(i2);
        t tVar = this.mScrollListener;
        if (tVar != null) {
            tVar.a(this, i2);
        }
        List<t> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).a(this, i2);
            }
        }
    }

    public void dispatchOnScrolled(int i2, int i3) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        onScrolled(i2, i3);
        t tVar = this.mScrollListener;
        if (tVar != null) {
            tVar.a(this, i2, i3);
        }
        List<t> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).a(this, i2, i3);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i2;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            d0 d0Var = this.mPendingAccessibilityImportanceChange.get(size);
            if (d0Var.a.getParent() == this && !d0Var.p() && (i2 = d0Var.q) != -1) {
                c.h.l.p.h(d0Var.a, i2);
                d0Var.q = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z2;
        float paddingRight;
        float paddingBottom;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.mItemDecorations.get(i2).b(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom2 = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom2, 0.0f);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                paddingRight = getPaddingRight() + (-getWidth());
                paddingBottom = getPaddingBottom() + (-getHeight());
            } else {
                paddingRight = -getWidth();
                paddingBottom = -getHeight();
            }
            canvas.translate(paddingRight, paddingBottom);
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(iSave4);
        }
        if ((z2 || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.c()) ? z2 : true) {
            c.h.l.p.C(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public void ensureBottomGlow() {
        int measuredWidth;
        int measuredHeight;
        if (this.mBottomGlow != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.mEdgeEffectFactory.a(this);
        this.mBottomGlow = edgeEffectA;
        if (this.mClipToPadding) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectA.setSize(measuredWidth, measuredHeight);
    }

    public void ensureLeftGlow() {
        int measuredHeight;
        int measuredWidth;
        if (this.mLeftGlow != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.mEdgeEffectFactory.a(this);
        this.mLeftGlow = edgeEffectA;
        if (this.mClipToPadding) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectA.setSize(measuredHeight, measuredWidth);
    }

    public void ensureRightGlow() {
        int measuredHeight;
        int measuredWidth;
        if (this.mRightGlow != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.mEdgeEffectFactory.a(this);
        this.mRightGlow = edgeEffectA;
        if (this.mClipToPadding) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectA.setSize(measuredHeight, measuredWidth);
    }

    public void ensureTopGlow() {
        int measuredWidth;
        int measuredHeight;
        if (this.mTopGlow != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.mEdgeEffectFactory.a(this);
        this.mTopGlow = edgeEffectA;
        if (this.mClipToPadding) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectA.setSize(measuredWidth, measuredHeight);
    }

    public String exceptionLabel() {
        StringBuilder sbA = d.a.a.a.a.a(RuntimeHttpUtils.SPACE);
        sbA.append(super.toString());
        sbA.append(", adapter:");
        sbA.append(this.mAdapter);
        sbA.append(", layout:");
        sbA.append(this.mLayout);
        sbA.append(", context:");
        sbA.append(getContext());
        return sbA.toString();
    }

    public final void fillRemainingScrollValues(a0 a0Var) {
        if (getScrollState() != 2) {
            a0Var.o = 0;
            a0Var.p = 0;
        } else {
            OverScroller overScroller = this.mViewFlinger.f352d;
            a0Var.o = overScroller.getFinalX() - overScroller.getCurrX();
            a0Var.p = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public View findChildViewUnder(float f2, float f3) {
        for (int iA = this.mChildHelper.a() - 1; iA >= 0; iA--) {
            View viewB = this.mChildHelper.b(iA);
            float translationX = viewB.getTranslationX();
            float translationY = viewB.getTranslationY();
            if (f2 >= viewB.getLeft() + translationX && f2 <= viewB.getRight() + translationX && f3 >= viewB.getTop() + translationY && f3 <= viewB.getBottom() + translationY) {
                return viewB;
            }
        }
        return null;
    }

    public View findContainingItemView(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public d0 findContainingViewHolder(View view) {
        View viewFindContainingItemView = findContainingItemView(view);
        if (viewFindContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(viewFindContainingItemView);
    }

    public d0 findViewHolderForAdapterPosition(int i2) {
        d0 d0Var = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int iB = this.mChildHelper.b();
        for (int i3 = 0; i3 < iB; i3++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i3));
            if (childViewHolderInt != null && !childViewHolderInt.j() && getAdapterPositionFor(childViewHolderInt) == i2) {
                if (!this.mChildHelper.c(childViewHolderInt.a)) {
                    return childViewHolderInt;
                }
                d0Var = childViewHolderInt;
            }
        }
        return d0Var;
    }

    public d0 findViewHolderForItemId(long j2) {
        g gVar = this.mAdapter;
        d0 d0Var = null;
        if (gVar != null && gVar.f358b) {
            int iB = this.mChildHelper.b();
            for (int i2 = 0; i2 < iB; i2++) {
                d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i2));
                if (childViewHolderInt != null && !childViewHolderInt.j() && childViewHolderInt.f357e == j2) {
                    if (!this.mChildHelper.c(childViewHolderInt.a)) {
                        return childViewHolderInt;
                    }
                    d0Var = childViewHolderInt;
                }
            }
        }
        return d0Var;
    }

    public d0 findViewHolderForLayoutPosition(int i2) {
        return findViewHolderForPosition(i2, false);
    }

    @Deprecated
    public d0 findViewHolderForPosition(int i2) {
        return findViewHolderForPosition(i2, false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    public d0 findViewHolderForPosition(int i2, boolean z2) {
        int iB = this.mChildHelper.b();
        d0 d0Var = null;
        for (int i3 = 0; i3 < iB; i3++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i3));
            if (childViewHolderInt != null && !childViewHolderInt.j()) {
                if (z2) {
                    if (childViewHolderInt.f355c != i2) {
                        continue;
                    } else {
                        if (this.mChildHelper.c(childViewHolderInt.a)) {
                            return childViewHolderInt;
                        }
                        d0Var = childViewHolderInt;
                    }
                } else if (childViewHolderInt.d() != i2) {
                    continue;
                } else {
                    if (this.mChildHelper.c(childViewHolderInt.a)) {
                        return childViewHolderInt;
                    }
                    d0Var = childViewHolderInt;
                }
            }
        }
        return d0Var;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x0107  */
    /* JADX WARN: Code duplicated, block: B:96:0x0113  */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean fling(int i2, int i3) {
        boolean z2;
        int minFlingVelocity;
        boolean z3;
        int i4;
        int i5;
        int iF;
        View viewA;
        int iJ;
        PointF pointFA;
        int iA;
        int iA2;
        o oVar = this.mLayout;
        if (oVar == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.mLayoutSuppressed) {
            return false;
        }
        boolean zA = oVar.a();
        boolean zB = this.mLayout.b();
        int i6 = (!zA || Math.abs(i2) < this.mMinFlingVelocity) ? 0 : i2;
        int i7 = (!zB || Math.abs(i3) < this.mMinFlingVelocity) ? 0 : i3;
        if (i6 == 0 && i7 == 0) {
            return false;
        }
        float f2 = i6;
        float f3 = i7;
        if (!dispatchNestedPreFling(f2, f3)) {
            boolean z4 = zA || zB;
            dispatchNestedFling(f2, f3, z4);
            r rVar = this.mOnFlingListener;
            if (rVar != null) {
                c.s.d.w wVar = (c.s.d.w) rVar;
                o layoutManager = wVar.a.getLayoutManager();
                if (layoutManager == 0 || wVar.a.getAdapter() == null || (Math.abs(i7) <= (minFlingVelocity = wVar.a.getMinFlingVelocity()) && Math.abs(i6) <= minFlingVelocity)) {
                    z2 = false;
                } else {
                    boolean z5 = layoutManager instanceof z.b;
                    if (z5) {
                        c.s.d.x xVar = !z5 ? null : new c.s.d.x(wVar, wVar.a.getContext());
                        if (xVar == null) {
                            z3 = false;
                        } else {
                            c.s.d.p pVar = (c.s.d.p) wVar;
                            if (!z5 || (iF = layoutManager.f()) == 0 || (viewA = pVar.a(layoutManager)) == null || (iJ = layoutManager.j(viewA)) == -1 || (pointFA = ((z.b) layoutManager).a((i5 = iF - 1))) == null) {
                                i4 = -1;
                                i5 = -1;
                            } else {
                                if (layoutManager.a()) {
                                    iA = pVar.a(layoutManager, pVar.b(layoutManager), i6, 0);
                                    if (pointFA.x < 0.0f) {
                                        iA = -iA;
                                    }
                                } else {
                                    iA = 0;
                                }
                                if (layoutManager.b()) {
                                    iA2 = pVar.a(layoutManager, pVar.c(layoutManager), 0, i7);
                                    if (pointFA.y < 0.0f) {
                                        iA2 = -iA2;
                                    }
                                } else {
                                    iA2 = 0;
                                }
                                if (layoutManager.b()) {
                                    iA = iA2;
                                }
                                if (iA == 0) {
                                    i4 = -1;
                                    i5 = -1;
                                } else {
                                    int i8 = iJ + iA;
                                    if (i8 < 0) {
                                        i8 = 0;
                                    }
                                    if (i8 < iF) {
                                        i5 = i8;
                                    }
                                    i4 = -1;
                                }
                            }
                            if (i5 == i4) {
                                z3 = false;
                            } else {
                                xVar.a = i5;
                                layoutManager.a(xVar);
                                z3 = true;
                            }
                        }
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    return true;
                }
            }
            if (z4) {
                int i9 = zA ? 1 : 0;
                if (zB) {
                    i9 |= 2;
                }
                startNestedScroll(i9, 1);
                int i10 = this.mMaxFlingVelocity;
                int iMax = Math.max(-i10, Math.min(i6, i10));
                int i11 = this.mMaxFlingVelocity;
                int iMax2 = Math.max(-i11, Math.min(i7, i11));
                c0 c0Var = this.mViewFlinger;
                RecyclerView.this.setScrollState(2);
                c0Var.f351c = 0;
                c0Var.f350b = 0;
                Interpolator interpolator = c0Var.f353e;
                Interpolator interpolator2 = sQuinticInterpolator;
                if (interpolator != interpolator2) {
                    c0Var.f353e = interpolator2;
                    c0Var.f352d = new OverScroller(RecyclerView.this.getContext(), sQuinticInterpolator);
                }
                c0Var.f352d.fling(0, 0, iMax, iMax2, UNDEFINED_DURATION, Integer.MAX_VALUE, UNDEFINED_DURATION, Integer.MAX_VALUE);
                c0Var.a();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View viewA;
        boolean z2;
        View viewA2 = this.mLayout.a(view, i2);
        if (viewA2 != null) {
            return viewA2;
        }
        boolean z3 = (this.mAdapter == null || this.mLayout == null || isComputingLayout() || this.mLayoutSuppressed) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z3 && (i2 == 2 || i2 == 1)) {
            if (this.mLayout.b()) {
                int i3 = i2 == 2 ? 130 : 33;
                z2 = focusFinder.findNextFocus(this, view, i3) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i2 = i3;
                }
            } else {
                z2 = false;
            }
            if (!z2 && this.mLayout.a()) {
                int i4 = (this.mLayout.g() == 1) ^ (i2 == 2) ? 66 : 17;
                boolean z4 = focusFinder.findNextFocus(this, view, i4) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i2 = i4;
                }
                z2 = z4;
            }
            if (z2) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.a(view, i2, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            viewA = focusFinder.findNextFocus(this, view, i2);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (viewFindNextFocus == null && z3) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                viewA = this.mLayout.a(view, i2, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            } else {
                viewA = viewFindNextFocus;
            }
        }
        if (viewA == null || viewA.hasFocusable()) {
            return isPreferredNextFocus(view, viewA, i2) ? viewA : super.focusSearch(view, i2);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i2);
        }
        requestChildOnScreen(viewA, null);
        return view;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        o oVar = this.mLayout;
        if (oVar != null) {
            return oVar.c();
        }
        throw new IllegalStateException(d.a.a.a.a.a(this, d.a.a.a.a.a("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        o oVar = this.mLayout;
        if (oVar != null) {
            return oVar.a(getContext(), attributeSet);
        }
        throw new IllegalStateException(d.a.a.a.a.a(this, d.a.a.a.a.a("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        o oVar = this.mLayout;
        if (oVar != null) {
            return oVar.a(layoutParams);
        }
        throw new IllegalStateException(d.a.a.a.a.a(this, d.a.a.a.a.a("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public g getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionFor(d0 d0Var) {
        if (d0Var.b(524) || !d0Var.g()) {
            return -1;
        }
        c.s.d.a aVar = this.mAdapterHelper;
        int i2 = d0Var.f355c;
        int size = aVar.f1374b.size();
        for (int i3 = 0; i3 < size; i3++) {
            c.s.d.a.b bVar = aVar.f1374b.get(i3);
            int i4 = bVar.a;
            if (i4 != 1) {
                if (i4 == 2) {
                    int i5 = bVar.f1378b;
                    if (i5 <= i2) {
                        int i6 = bVar.f1380d;
                        if (i5 + i6 > i2) {
                            return -1;
                        }
                        i2 -= i6;
                    } else {
                        continue;
                    }
                } else if (i4 == 8) {
                    int i7 = bVar.f1378b;
                    if (i7 == i2) {
                        i2 = bVar.f1380d;
                    } else {
                        if (i7 < i2) {
                            i2--;
                        }
                        if (bVar.f1380d <= i2) {
                            i2++;
                        }
                    }
                }
            } else if (bVar.f1378b <= i2) {
                i2 += bVar.f1380d;
            }
        }
        return i2;
    }

    @Override // android.view.View
    public int getBaseline() {
        o oVar = this.mLayout;
        if (oVar == null) {
            return super.getBaseline();
        }
        if (oVar != null) {
            return -1;
        }
        throw null;
    }

    public long getChangedHolderKey(d0 d0Var) {
        return this.mAdapter.f358b ? d0Var.f357e : d0Var.f355c;
    }

    public int getChildAdapterPosition(View view) {
        d0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.c();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        j jVar = this.mChildDrawingOrderCallback;
        return jVar == null ? super.getChildDrawingOrder(i2, i3) : jVar.a(i2, i3);
    }

    public long getChildItemId(View view) {
        d0 childViewHolderInt;
        g gVar = this.mAdapter;
        if (gVar == null || !gVar.f358b || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.f357e;
    }

    public int getChildLayoutPosition(View view) {
        d0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.d();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public d0 getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public c.s.d.u getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public k getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public l getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        p pVar = (p) view.getLayoutParams();
        if (!pVar.f372c) {
            return pVar.f371b;
        }
        if (this.mState.g && (pVar.c() || pVar.a.h())) {
            return pVar.f371b;
        }
        Rect rect = pVar.f371b;
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i2).a(this.mTempRect, view, this, this.mState);
            int i3 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i3 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        pVar.f372c = false;
        return rect;
    }

    public n getItemDecorationAt(int i2) {
        int itemDecorationCount = getItemDecorationCount();
        if (i2 >= 0 && i2 < itemDecorationCount) {
            return this.mItemDecorations.get(i2);
        }
        throw new IndexOutOfBoundsException(i2 + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public o getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    public r getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public u getRecycledViewPool() {
        return this.mRecycler.b();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().b(0);
    }

    public boolean hasNestedScrollingParent(int i2) {
        return getScrollingChildHelper().a(i2) != null;
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.c();
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new c.s.d.a(new f());
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException(d.a.a.a.a.a(this, d.a.a.a.a.a("Trying to set fast scroller without both required drawables.")));
        }
        Resources resources = getContext().getResources();
        new c.s.d.l(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(c.s.b.fastscroll_default_thickness), resources.getDimensionPixelSize(c.s.b.fastscroll_minimum_range), resources.getDimensionPixelOffset(c.s.b.fastscroll_margin));
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() == 0) {
            return;
        }
        o oVar = this.mLayout;
        if (oVar != null) {
            oVar.a("Cannot invalidate item decorations during a scroll or layout");
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        l lVar = this.mItemAnimator;
        return lVar != null && lVar.c();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View, c.h.l.f
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f1072d;
    }

    public void jumpToPositionForSmoothScroller(int i2) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.h(i2);
        awakenScrollBars();
    }

    public void markItemDecorInsetsDirty() {
        int iB = this.mChildHelper.b();
        for (int i2 = 0; i2 < iB; i2++) {
            ((p) this.mChildHelper.d(i2).getLayoutParams()).f372c = true;
        }
        v vVar = this.mRecycler;
        int size = vVar.f379c.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) vVar.f379c.get(i3).a.getLayoutParams();
            if (pVar != null) {
                pVar.f372c = true;
            }
        }
    }

    public void markKnownViewsInvalid() {
        int iB = this.mChildHelper.b();
        for (int i2 = 0; i2 < iB; i2++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i2));
            if (childViewHolderInt != null && !childViewHolderInt.p()) {
                childViewHolderInt.a(6);
            }
        }
        markItemDecorInsetsDirty();
        v vVar = this.mRecycler;
        int size = vVar.f379c.size();
        for (int i3 = 0; i3 < size; i3++) {
            d0 d0Var = vVar.f379c.get(i3);
            if (d0Var != null) {
                d0Var.a(6);
                d0Var.a((Object) null);
            }
        }
        g gVar = RecyclerView.this.mAdapter;
        if (gVar == null || !gVar.f358b) {
            vVar.c();
        }
    }

    public void offsetChildrenHorizontal(int i2) {
        int iA = this.mChildHelper.a();
        for (int i3 = 0; i3 < iA; i3++) {
            this.mChildHelper.b(i3).offsetLeftAndRight(i2);
        }
    }

    public void offsetChildrenVertical(int i2) {
        int iA = this.mChildHelper.a();
        for (int i3 = 0; i3 < iA; i3++) {
            this.mChildHelper.b(i3).offsetTopAndBottom(i2);
        }
    }

    public void offsetPositionRecordsForInsert(int i2, int i3) {
        int iB = this.mChildHelper.b();
        for (int i4 = 0; i4 < iB; i4++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i4));
            if (childViewHolderInt != null && !childViewHolderInt.p() && childViewHolderInt.f355c >= i2) {
                childViewHolderInt.a(i3, false);
                this.mState.f = true;
            }
        }
        v vVar = this.mRecycler;
        int size = vVar.f379c.size();
        for (int i5 = 0; i5 < size; i5++) {
            d0 d0Var = vVar.f379c.get(i5);
            if (d0Var != null && d0Var.f355c >= i2) {
                d0Var.a(i3, true);
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iB = this.mChildHelper.b();
        int i11 = -1;
        if (i2 < i3) {
            i5 = i2;
            i4 = i3;
            i6 = -1;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i12 = 0; i12 < iB; i12++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i12));
            if (childViewHolderInt != null && (i10 = childViewHolderInt.f355c) >= i5 && i10 <= i4) {
                if (i10 == i2) {
                    childViewHolderInt.a(i3 - i2, false);
                } else {
                    childViewHolderInt.a(i6, false);
                }
                this.mState.f = true;
            }
        }
        v vVar = this.mRecycler;
        if (i2 < i3) {
            i8 = i2;
            i7 = i3;
        } else {
            i7 = i2;
            i8 = i3;
            i11 = 1;
        }
        int size = vVar.f379c.size();
        for (int i13 = 0; i13 < size; i13++) {
            d0 d0Var = vVar.f379c.get(i13);
            if (d0Var != null && (i9 = d0Var.f355c) >= i8 && i9 <= i7) {
                if (i9 == i2) {
                    d0Var.a(i3 - i2, false);
                } else {
                    d0Var.a(i11, false);
                }
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i2, int i3, boolean z2) {
        int i4 = i2 + i3;
        int iB = this.mChildHelper.b();
        for (int i5 = 0; i5 < iB; i5++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i5));
            if (childViewHolderInt != null && !childViewHolderInt.p()) {
                int i6 = childViewHolderInt.f355c;
                if (i6 >= i4) {
                    childViewHolderInt.a(-i3, z2);
                } else if (i6 >= i2) {
                    childViewHolderInt.a(8);
                    childViewHolderInt.a(-i3, z2);
                    childViewHolderInt.f355c = i2 - 1;
                }
                this.mState.f = true;
            }
        }
        v vVar = this.mRecycler;
        int size = vVar.f379c.size();
        while (true) {
            size--;
            if (size < 0) {
                requestLayout();
                return;
            }
            d0 d0Var = vVar.f379c.get(size);
            if (d0Var != null) {
                int i7 = d0Var.f355c;
                if (i7 >= i4) {
                    d0Var.a(-i3, z2);
                } else if (i7 >= i2) {
                    d0Var.a(8);
                    vVar.c(size);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        this.mIsAttached = true;
        this.mFirstLayoutComplete = this.mFirstLayoutComplete && !isLayoutRequested();
        o oVar = this.mLayout;
        if (oVar != null) {
            oVar.i = true;
        }
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK) {
            c.s.d.m mVar = c.s.d.m.f.get();
            this.mGapWorker = mVar;
            if (mVar == null) {
                this.mGapWorker = new c.s.d.m();
                Display displayG = c.h.l.p.g(this);
                float f2 = 60.0f;
                if (!isInEditMode() && displayG != null) {
                    float refreshRate = displayG.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f2 = refreshRate;
                    }
                }
                c.s.d.m mVar2 = this.mGapWorker;
                mVar2.f1422d = (long) (1.0E9f / f2);
                c.s.d.m.f.set(mVar2);
            }
            this.mGapWorker.f1420b.add(this);
        }
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        c.s.d.m mVar;
        super.onDetachedFromWindow();
        l lVar = this.mItemAnimator;
        if (lVar != null) {
            lVar.b();
        }
        stopScroll();
        this.mIsAttached = false;
        o oVar = this.mLayout;
        if (oVar != null) {
            v vVar = this.mRecycler;
            oVar.i = false;
            oVar.a(this, vVar);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        if (this.mViewInfoStore == null) {
            throw null;
        }
        while (c.s.d.z.a.f1452d.a() != null) {
        }
        if (!ALLOW_THREAD_GAP_WORK || (mVar = this.mGapWorker) == null) {
            return;
        }
        mVar.f1420b.remove(this);
        this.mGapWorker = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mItemDecorations.get(i2).a(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    public void onExitLayoutOrScroll(boolean z2) {
        int i2 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i2;
        if (i2 < 1) {
            this.mLayoutOrScrollCounter = 0;
            if (z2) {
                dispatchContentChangedIfNecessary();
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float axisValue;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.mLayout.b() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.mLayout.a() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.mLayout.b()) {
                    f2 = -axisValue2;
                } else if (this.mLayout.a()) {
                    axisValue = axisValue2;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                }
            } else {
                f2 = 0.0f;
            }
            if (f2 != 0.0f || axisValue != 0.0f) {
                scrollByInternal((int) (axisValue * this.mScaledHorizontalScrollFactor), (int) (f2 * this.mScaledVerticalScrollFactor), motionEvent);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(motionEvent)) {
            cancelScroll();
            return true;
        }
        o oVar = this.mLayout;
        if (oVar == null) {
            return false;
        }
        boolean zA = oVar.a();
        boolean zB = this.mLayout.b();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.mIgnoreMotionEventTillDown) {
                this.mIgnoreMotionEventTillDown = false;
            }
            this.mScrollPointerId = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x2;
            this.mInitialTouchX = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y2;
            this.mInitialTouchY = y2;
            if (this.mScrollState == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = zA ? 1 : 0;
            if (zB) {
                i2 |= 2;
            }
            startNestedScroll(i2, 0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (iFindPointerIndex < 0) {
                StringBuilder sbA = d.a.a.a.a.a("Error processing scroll; pointer index for id ");
                sbA.append(this.mScrollPointerId);
                sbA.append(" not found. Did any MotionEvents get skipped?");
                Log.e(TAG, sbA.toString());
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.mScrollState != 1) {
                int i3 = x3 - this.mInitialTouchX;
                int i4 = y3 - this.mInitialTouchY;
                if (!zA || Math.abs(i3) <= this.mTouchSlop) {
                    z2 = false;
                } else {
                    this.mLastTouchX = x3;
                    z2 = true;
                }
                if (zB && Math.abs(i4) > this.mTouchSlop) {
                    this.mLastTouchY = y3;
                    z2 = true;
                }
                if (z2) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            cancelScroll();
        } else if (actionMasked == 5) {
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x4;
            this.mInitialTouchX = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y4;
            this.mInitialTouchY = y4;
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return this.mScrollState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        c.h.h.b.a(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        c.h.h.b.a();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        o oVar = this.mLayout;
        if (oVar == null) {
            defaultOnMeasure(i2, i3);
            return;
        }
        boolean z2 = false;
        if (oVar.o()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.mLayout.a(this.mRecycler, this.mState, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z2 = true;
            }
            if (z2 || this.mAdapter == null) {
                return;
            }
            if (this.mState.f347d == 1) {
                dispatchLayoutStep1();
            }
            this.mLayout.a(i2, i3);
            this.mState.i = true;
            dispatchLayoutStep2();
            this.mLayout.b(i2, i3);
            if (this.mLayout.s()) {
                this.mLayout.a(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.mState.i = true;
                dispatchLayoutStep2();
                this.mLayout.b(i2, i3);
                return;
            }
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.a(this.mRecycler, this.mState, i2, i3);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            processAdapterUpdatesAndSetAnimationFlags();
            onExitLayoutOrScroll();
            a0 a0Var = this.mState;
            if (a0Var.k) {
                a0Var.g = true;
            } else {
                this.mAdapterHelper.b();
                this.mState.g = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        g gVar = this.mAdapter;
        if (gVar != null) {
            this.mState.f348e = gVar.a();
        } else {
            this.mState.f348e = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.a(this.mRecycler, this.mState, i2, i3);
        stopInterceptRequestLayout(false);
        this.mState.g = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof y)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y yVar = (y) parcelable;
        this.mPendingSavedState = yVar;
        super.onRestoreInstanceState(yVar.f1129b);
        o oVar = this.mLayout;
        if (oVar == null || (parcelable2 = this.mPendingSavedState.f382d) == null) {
            return;
        }
        oVar.a(parcelable2);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        y yVar = new y(super.onSaveInstanceState());
        y yVar2 = this.mPendingSavedState;
        if (yVar2 != null) {
            yVar.f382d = yVar2.f382d;
        } else {
            o oVar = this.mLayout;
            yVar.f382d = oVar != null ? oVar.q() : null;
        }
        return yVar;
    }

    public void onScrollStateChanged(int i2) {
    }

    public void onScrolled(int i2, int i3) {
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d9 A[PHI: r0
      0x00d9: PHI (r0v44 int) = (r0v31 int), (r0v48 int) binds: [B:41:0x00c4, B:46:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        boolean z3 = false;
        if (this.mLayoutSuppressed || this.mIgnoreMotionEventTillDown) {
            return false;
        }
        if (dispatchToOnItemTouchListeners(motionEvent)) {
            cancelScroll();
            return true;
        }
        o oVar = this.mLayout;
        if (oVar == null) {
            return false;
        }
        boolean zA = oVar.a();
        boolean zB = this.mLayout.b();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.mNestedOffsets;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            this.mScrollPointerId = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x2;
            this.mInitialTouchX = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y2;
            this.mInitialTouchY = y2;
            int i2 = zA ? 1 : 0;
            if (zB) {
                i2 |= 2;
            }
            startNestedScroll(i2, 0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.addMovement(motionEventObtain);
            this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
            float f2 = zA ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
            float f3 = zB ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
            if ((f2 == 0.0f && f3 == 0.0f) || !fling((int) f2, (int) f3)) {
                setScrollState(0);
            }
            resetScroll();
            z3 = true;
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (iFindPointerIndex < 0) {
                StringBuilder sbA = d.a.a.a.a.a("Error processing scroll; pointer index for id ");
                sbA.append(this.mScrollPointerId);
                sbA.append(" not found. Did any MotionEvents get skipped?");
                Log.e(TAG, sbA.toString());
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            int iMax = this.mLastTouchX - x3;
            int iMax2 = this.mLastTouchY - y3;
            if (this.mScrollState != 1) {
                if (zA) {
                    int i3 = this.mTouchSlop;
                    iMax = iMax > 0 ? Math.max(0, iMax - i3) : Math.min(0, iMax + i3);
                    if (iMax != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (zB) {
                    int i4 = this.mTouchSlop;
                    iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i4) : Math.min(0, iMax2 + i4);
                    if (iMax2 != 0) {
                        z2 = true;
                    }
                }
                if (z2) {
                    setScrollState(1);
                }
            }
            int i5 = iMax;
            int i6 = iMax2;
            if (this.mScrollState == 1) {
                int[] iArr3 = this.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                if (dispatchNestedPreScroll(zA ? i5 : 0, zB ? i6 : 0, this.mReusableIntPair, this.mScrollOffset, 0)) {
                    int[] iArr4 = this.mReusableIntPair;
                    i5 -= iArr4[0];
                    i6 -= iArr4[1];
                    int[] iArr5 = this.mNestedOffsets;
                    int i7 = iArr5[0];
                    int[] iArr6 = this.mScrollOffset;
                    iArr5[0] = i7 + iArr6[0];
                    iArr5[1] = iArr5[1] + iArr6[1];
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                int i8 = i6;
                int[] iArr7 = this.mScrollOffset;
                this.mLastTouchX = x3 - iArr7[0];
                this.mLastTouchY = y3 - iArr7[1];
                if (scrollByInternal(zA ? i5 : 0, zB ? i8 : 0, motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (this.mGapWorker != null && (i5 != 0 || i8 != 0)) {
                    this.mGapWorker.a(this, i5, i8);
                }
            }
        } else if (actionMasked == 3) {
            cancelScroll();
        } else if (actionMasked == 5) {
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x4;
            this.mInitialTouchX = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y4;
            this.mInitialTouchY = y4;
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        if (!z3) {
            this.mVelocityTracker.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        c.h.l.p.a(this, this.mItemAnimatorRunner);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z2) {
        this.mDispatchItemsChangedEvent = z2 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(d0 d0Var, l.c cVar) {
        d0Var.a(0, ProgressReportingInputStream.NOTIFICATION_THRESHOLD);
        if (this.mState.h && d0Var.m() && !d0Var.j() && !d0Var.p()) {
            this.mViewInfoStore.f1451b.c(getChangedHolderKey(d0Var), d0Var);
        }
        this.mViewInfoStore.b(d0Var, cVar);
    }

    public void removeAndRecycleViews() {
        l lVar = this.mItemAnimator;
        if (lVar != null) {
            lVar.b();
        }
        o oVar = this.mLayout;
        if (oVar != null) {
            oVar.b(this.mRecycler);
            this.mLayout.c(this.mRecycler);
        }
        this.mRecycler.a();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        c.s.d.b bVar = this.mChildHelper;
        int iIndexOfChild = RecyclerView.this.indexOfChild(view);
        boolean z2 = true;
        if (iIndexOfChild == -1) {
            bVar.d(view);
        } else if (bVar.f1381b.c(iIndexOfChild)) {
            bVar.f1381b.d(iIndexOfChild);
            bVar.d(view);
            ((e) bVar.a).b(iIndexOfChild);
        } else {
            z2 = false;
        }
        if (z2) {
            d0 childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.b(childViewHolderInt);
            this.mRecycler.a(childViewHolderInt);
        }
        stopInterceptRequestLayout(!z2);
        return z2;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z2) {
        d0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.l()) {
                childViewHolderInt.j &= -257;
            } else if (!childViewHolderInt.p()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(d.a.a.a.a.a(this, sb));
            }
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z2);
    }

    public void removeItemDecoration(n nVar) {
        o oVar = this.mLayout;
        if (oVar != null) {
            oVar.a("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(nVar);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i2) {
        int itemDecorationCount = getItemDecorationCount();
        if (i2 >= 0 && i2 < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i2));
            return;
        }
        throw new IndexOutOfBoundsException(i2 + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(q qVar) {
        List<q> list = this.mOnChildAttachStateListeners;
        if (list == null) {
            return;
        }
        list.remove(qVar);
    }

    public void removeOnItemTouchListener(s sVar) {
        this.mOnItemTouchListeners.remove(sVar);
        if (this.mInterceptingOnItemTouchListener == sVar) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(t tVar) {
        List<t> list = this.mScrollListeners;
        if (list != null) {
            list.remove(tVar);
        }
    }

    public void repositionShadowingViews() {
        d0 d0Var;
        int iA = this.mChildHelper.a();
        for (int i2 = 0; i2 < iA; i2++) {
            View viewB = this.mChildHelper.b(i2);
            d0 childViewHolder = getChildViewHolder(viewB);
            if (childViewHolder != null && (d0Var = childViewHolder.i) != null) {
                View view = d0Var.a;
                int left = viewB.getLeft();
                int top = viewB.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.a(this, view, view2) && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.mLayout.a(this, view, rect, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        int size = this.mOnItemTouchListeners.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mOnItemTouchListeners.get(i2).a(z2);
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int iB = this.mChildHelper.b();
        for (int i2 = 0; i2 < iB; i2++) {
            d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i2));
            if (!childViewHolderInt.p() && childViewHolderInt.f356d == -1) {
                childViewHolderInt.f356d = childViewHolderInt.f355c;
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        o oVar = this.mLayout;
        if (oVar == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean zA = oVar.a();
        boolean zB = this.mLayout.b();
        if (zA || zB) {
            if (!zA) {
                i2 = 0;
            }
            if (!zB) {
                i3 = 0;
            }
            scrollByInternal(i2, i3, null);
        }
    }

    public boolean scrollByInternal(int i2, int i3, MotionEvent motionEvent) {
        int i4;
        int i5;
        int i6;
        int i7;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i2, i3, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i4 = i9;
            i5 = i8;
            i6 = i2 - i8;
            i7 = i3 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i5, i4, i6, i7, this.mScrollOffset, 0, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i10 = i6 - iArr4[0];
        int i11 = i7 - iArr4[1];
        boolean z2 = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i12 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        this.mLastTouchX = i12 - iArr5[0];
        this.mLastTouchY -= iArr5[1];
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null) {
                if (!((motionEvent.getSource() & 8194) == 8194)) {
                    pullGlows(motionEvent.getX(), i10, motionEvent.getY(), i11);
                }
            }
            considerReleasingGlowsOnScroll(i2, i3);
        }
        if (i5 != 0 || i4 != 0) {
            dispatchOnScrolled(i5, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z2 && i5 == 0 && i4 == 0) ? false : true;
    }

    public void scrollStep(int i2, int i3, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        c.h.h.b.a(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int iA = i2 != 0 ? this.mLayout.a(i2, this.mRecycler, this.mState) : 0;
        int iB = i3 != 0 ? this.mLayout.b(i3, this.mRecycler, this.mState) : 0;
        c.h.h.b.a();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = iA;
            iArr[1] = iB;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i2) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        o oVar = this.mLayout;
        if (oVar == null) {
            Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.h(i2);
            awakenScrollBars();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (shouldDeferAccessibilityEvent(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(c.s.d.u uVar) {
        this.mAccessibilityDelegate = uVar;
        c.h.l.p.a(this, uVar);
    }

    public void setAdapter(g gVar) {
        setLayoutFrozen(false);
        setAdapterInternal(gVar, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(j jVar) {
        if (jVar == this.mChildDrawingOrderCallback) {
            return;
        }
        this.mChildDrawingOrderCallback = jVar;
        setChildrenDrawingOrderEnabled(jVar != null);
    }

    public boolean setChildImportantForAccessibilityInternal(d0 d0Var, int i2) {
        if (!isComputingLayout()) {
            c.h.l.p.h(d0Var.a, i2);
            return true;
        }
        d0Var.q = i2;
        this.mPendingAccessibilityImportanceChange.add(d0Var);
        return false;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z2;
        super.setClipToPadding(z2);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(k kVar) {
        if (kVar == null) {
            throw null;
        }
        this.mEdgeEffectFactory = kVar;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z2) {
        this.mHasFixedSize = z2;
    }

    public void setItemAnimator(l lVar) {
        l lVar2 = this.mItemAnimator;
        if (lVar2 != null) {
            lVar2.b();
            this.mItemAnimator.a = null;
        }
        this.mItemAnimator = lVar;
        if (lVar != null) {
            lVar.a = this.mItemAnimatorListener;
        }
    }

    public void setItemViewCacheSize(int i2) {
        v vVar = this.mRecycler;
        vVar.f381e = i2;
        vVar.d();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(o oVar) {
        if (oVar == this.mLayout) {
            return;
        }
        stopScroll();
        if (this.mLayout != null) {
            l lVar = this.mItemAnimator;
            if (lVar != null) {
                lVar.b();
            }
            this.mLayout.b(this.mRecycler);
            this.mLayout.c(this.mRecycler);
            this.mRecycler.a();
            if (this.mIsAttached) {
                o oVar2 = this.mLayout;
                v vVar = this.mRecycler;
                oVar2.i = false;
                oVar2.a(this, vVar);
            }
            this.mLayout.c((RecyclerView) null);
            this.mLayout = null;
        } else {
            this.mRecycler.a();
        }
        c.s.d.b bVar = this.mChildHelper;
        c.s.d.b.a aVar = bVar.f1381b;
        aVar.a = 0L;
        c.s.d.b.a aVar2 = aVar.f1383b;
        if (aVar2 != null) {
            aVar2.b();
        }
        int size = bVar.f1382c.size();
        while (true) {
            size--;
            if (size < 0) {
                e eVar = (e) bVar.a;
                int iA = eVar.a();
                for (int i2 = 0; i2 < iA; i2++) {
                    View viewA = eVar.a(i2);
                    RecyclerView.this.dispatchChildDetached(viewA);
                    viewA.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
                this.mLayout = oVar;
                if (oVar != null) {
                    if (oVar.f364b != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("LayoutManager ");
                        sb.append(oVar);
                        sb.append(" is already attached to a RecyclerView:");
                        throw new IllegalArgumentException(d.a.a.a.a.a(oVar.f364b, sb));
                    }
                    oVar.c(this);
                    if (this.mIsAttached) {
                        this.mLayout.i = true;
                    }
                }
                this.mRecycler.d();
                requestLayout();
                return;
            }
            c.s.d.b.InterfaceC0044b interfaceC0044b = bVar.a;
            View view = bVar.f1382c.get(size);
            e eVar2 = (e) interfaceC0044b;
            if (eVar2 == null) {
                throw null;
            }
            d0 childViewHolderInt = getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                RecyclerView.this.setChildImportantForAccessibilityInternal(childViewHolderInt, childViewHolderInt.p);
                childViewHolderInt.p = 0;
            }
            bVar.f1382c.remove(size);
        }
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        c.h.l.g scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f1072d) {
            c.h.l.p.E(scrollingChildHelper.f1071c);
        }
        scrollingChildHelper.f1072d = z2;
    }

    public void setOnFlingListener(r rVar) {
        this.mOnFlingListener = rVar;
    }

    @Deprecated
    public void setOnScrollListener(t tVar) {
        this.mScrollListener = tVar;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.mPreserveFocusAfterLayout = z2;
    }

    public void setRecycledViewPool(u uVar) {
        v vVar = this.mRecycler;
        u uVar2 = vVar.g;
        if (uVar2 != null) {
            uVar2.f374b--;
        }
        vVar.g = uVar;
        if (uVar == null || RecyclerView.this.getAdapter() == null) {
            return;
        }
        vVar.g.f374b++;
    }

    public void setRecyclerListener(w wVar) {
        this.mRecyclerListener = wVar;
    }

    public void setScrollState(int i2) {
        if (i2 == this.mScrollState) {
            return;
        }
        this.mScrollState = i2;
        if (i2 != 2) {
            stopScrollersInternal();
        }
        dispatchOnScrollStateChanged(i2);
    }

    public void setScrollingTouchSlop(int i2) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 == 0) {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else if (i2 != 1) {
            Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else {
            scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        }
        this.mTouchSlop = scaledTouchSlop;
    }

    public void setViewCacheExtension(b0 b0Var) {
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int contentChangeTypes = (accessibilityEvent == null || Build.VERSION.SDK_INT < 19) ? 0 : accessibilityEvent.getContentChangeTypes();
        this.mEatenAccessibilityChangeFlags |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        return true;
    }

    public void smoothScrollBy(int i2, int i3) {
        smoothScrollBy(i2, i3, null);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator) {
        smoothScrollBy(i2, i3, interpolator, UNDEFINED_DURATION);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator, int i4) {
        smoothScrollBy(i2, i3, interpolator, i4, false);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator, int i4, boolean z2) {
        o oVar = this.mLayout;
        if (oVar == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!oVar.a()) {
            i2 = 0;
        }
        if (!this.mLayout.b()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        if (!(i4 == Integer.MIN_VALUE || i4 > 0)) {
            scrollBy(i2, i3);
            return;
        }
        if (z2) {
            int i5 = i2 != 0 ? 1 : 0;
            if (i3 != 0) {
                i5 |= 2;
            }
            startNestedScroll(i5, 1);
        }
        this.mViewFlinger.a(i2, i3, i4, interpolator);
    }

    public void smoothScrollToPosition(int i2) {
        if (this.mLayoutSuppressed) {
            return;
        }
        o oVar = this.mLayout;
        if (oVar == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.a(this, this.mState, i2);
        }
    }

    public void startInterceptRequestLayout() {
        int i2 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i2;
        if (i2 != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().a(i2, 0);
    }

    public boolean startNestedScroll(int i2, int i3) {
        return getScrollingChildHelper().a(i2, i3);
    }

    public void stopInterceptRequestLayout(boolean z2) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z2 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z2 && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View, c.h.l.f
    public void stopNestedScroll() {
        getScrollingChildHelper().c(0);
    }

    public void stopNestedScroll(int i2) {
        getScrollingChildHelper().c(i2);
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z2) {
        if (z2 != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (z2) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.mLayoutSuppressed = true;
                this.mIgnoreMotionEventTillDown = true;
                stopScroll();
                return;
            }
            this.mLayoutSuppressed = false;
            if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                requestLayout();
            }
            this.mLayoutWasDefered = false;
        }
    }

    public void swapAdapter(g gVar, boolean z2) {
        setLayoutFrozen(false);
        setAdapterInternal(gVar, true, z2);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i2, int i3, Object obj) {
        int i4;
        int i5;
        int iB = this.mChildHelper.b();
        int i6 = i3 + i2;
        for (int i7 = 0; i7 < iB; i7++) {
            View viewD = this.mChildHelper.d(i7);
            d0 childViewHolderInt = getChildViewHolderInt(viewD);
            if (childViewHolderInt != null && !childViewHolderInt.p() && (i5 = childViewHolderInt.f355c) >= i2 && i5 < i6) {
                childViewHolderInt.a(2);
                childViewHolderInt.a(obj);
                ((p) viewD.getLayoutParams()).f372c = true;
            }
        }
        v vVar = this.mRecycler;
        int size = vVar.f379c.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            d0 d0Var = vVar.f379c.get(size);
            if (d0Var != null && (i4 = d0Var.f355c) >= i2 && i4 < i6) {
                d0Var.a(2);
                vVar.c(size);
            }
        }
    }
}
